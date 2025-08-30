package com.example.firstjetpack

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstjetpack.ui.theme.FirstJetpackTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstJetpackApp()
        }
    }
}

@Composable
fun FirstJetpackApp(){
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.width(IntrinsicSize.Min).height(IntrinsicSize.Min)
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.width(IntrinsicSize.Min).height(IntrinsicSize.Min)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                calculate(number1, number2, "+")?.let { result = it }
                Toast.makeText(context,"Add button clicked $result", Toast.LENGTH_SHORT).show()
                    ?: Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
            }) { Text("+") }

            Button(onClick = {
                calculate(number1, number2, "-")?.let { result = it }
                Toast.makeText(context,"Minus button clicked $result", Toast.LENGTH_SHORT).show()
                    ?: Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
            }) { Text("-") }

            Button(onClick = {
                calculate(number1, number2, "*")?.let { result = it }
                Toast.makeText(context,"Multiply button clicked $result", Toast.LENGTH_SHORT).show()
                    ?: Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
            }) { Text("*") }

            Button(onClick = {
                calculate(number1, number2, "/")?.let { result = it }
                Toast.makeText(context,"Division button clicked $result", Toast.LENGTH_SHORT).show()
                    ?: Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
            }) { Text("/") }

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "Result: $result",
                modifier = Modifier.padding(8.dp)
            )


        }





    }
}

fun calculate(number1: String, number2: String, operator: String): String? {
    val num1 = number1.toDoubleOrNull()
    val num2 = number2.toDoubleOrNull()
    if(num1 == null || num2 == null)return null

    return when (operator) {
        "+" -> (num1 + num2).toString()
        "-" -> (num1 - num2).toString()
        "*" -> (num1 * num2).toString()
        "/" -> if (num2 != 0.0) (num1 / num2).toString() else "Division by zero"
        else -> null
    }
}

        @Preview(showBackground = true)
        @Composable
        fun FirstJetpackPreview() {
            FirstJetpackApp()
        }