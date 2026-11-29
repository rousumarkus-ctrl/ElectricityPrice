package com.example.electricityprice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.electricityprice.ui.theme.ElectricityPriceTheme
import kotlin.math.ceil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ElectricityPriceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ElectricityCalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ElectricityCalculator(modifier: Modifier = Modifier) {
    var consumption by remember { mutableStateOf("") }
    var price by remember { mutableFloatStateOf(0.25f) }
    var reducedVat by remember { mutableStateOf(false) }
    val ceilPrice = ceil(price*100f)/100f
    val vat = if(reducedVat) 0.1f else 0.255f
    val consumptionFloat = consumption.toFloatOrNull()?:0f
    val cost = consumptionFloat*ceilPrice*(1+vat)
    Column( modifier=modifier) {
        Text(
            text = "Cost of electricity"
        )
        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = String.format("Price/kWh %.2f",ceilPrice)
        )
        Slider(
            value = price,
            onValueChange = { price = it },
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )
            Text(
                text = "VAT 10%"
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = String.format("%.0f€",cost),
                modifier = Modifier.padding(all = 10.dp)
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ElectricityPriceTheme {
        ElectricityCalculator()
    }
}