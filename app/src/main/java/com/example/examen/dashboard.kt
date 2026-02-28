package com.example.examen

import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun PantallaInicio(){
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFFFFFFF)).padding(8.dp)) {
        Column(modifier = Modifier.fillMaxSize().background(Color(0xFF2DB1CD)).padding(8.dp)) {
            Column(modifier = Modifier.background(Color(0xFF2DB1CD)).width(5000.dp).padding(8.dp),
                horizontalAlignment = Alignment.End) {
                Button(onClick = {

                }, colors = ButtonDefaults.buttonColors(
                    contentColor = Color(0xFF1CC02B),
                    containerColor = Color(0xFF110606)
                )){
                    Text(text = "Apagar")
                }


            }
            Row(modifier = Modifier.size(400.dp).background(Color(0xFF000000))) {


            }
            Row(modifier = Modifier.background(Color(0xFF2DB1CD))) {
                Column (modifier = Modifier.width(200.dp).background(Color(0xFF2DB1CD)).padding(10.dp)) {
                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF2DB1CD)
                    )){
                        Text(text = "⬆️")
                    }
                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF2DB1CD),

                        )){
                        Text(text = "➡️")
                    }


                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF2DB1CD)
                    )){
                        Text(text = "⬅️")
                    }

                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF2DB1CD)
                    )){
                        Text(text = "⬇️")
                    }



                }
                Column (modifier = Modifier.width(200.dp).background(Color(0xFF2DB1CD)).padding(10.dp)) {
                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF110606)
                    )){
                        Text(text = "A")
                    }
                    Spacer(modifier = Modifier.height(30.dp))
                    Spacer(modifier = Modifier.width(30.dp))

                    Button(onClick = {

                    }, colors = ButtonDefaults.buttonColors(
                        contentColor = Color(0xFF1CC02B),
                        containerColor = Color(0xFF110606)
                    )){
                        Text(text = "B")
                    }
                }
            }

            Column (modifier = Modifier.width(270.dp).background(Color(0xFF2DB1CD)).padding(10.dp),
                horizontalAlignment = Alignment.End) {
                Spacer(modifier = Modifier.height(90.dp))

                Text("Nientiendo ISND 5DS",Modifier.background(color = Color(0xFF2DB1CD)),
                    color=Color.White,
                    fontSize = 18.sp)
            }


        }
    }}

