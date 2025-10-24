// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
//     var car1=car()
//    car1.name="Tesla"
//    car1.model="cybertrack"
//    car1.horsePower=35
//
//    println(car1.model)
//    println(car1.horsePower)
//    println(car1.name)
    val breadFromFrodo = readln()
    val breadFromSam = readln()
    var resut=totalLembas(breadFromFrodo,breadFromSam)


    // write your code here

}
fun totalLembas(first: String, second: String) {
    print(first.toInt() + second.toInt())
}





    class car(){
        var name=""
         var model=""
        var horsePower:Int?=10
        fun move(){
            println("this car ccan move if yu dirive ")

        }
        fun  runFast(gear:Int):String{
           

          return when{

                gear <=5->"The car speed is ${gear*5}"
                gear > 5 && gear <= 10 -> "The car speed is ${gear * 10}"
                gear >10 -> "the speed isvery high"
                else -> "the car speed is${gear}"
            }

             }
    }







