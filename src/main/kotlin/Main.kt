fun main() {
    val numbers = listOf(1, 2, 4, 7, 13, 9, 23)

    // map applies the isPrime function to each element of the list
    val result = numbers.map { isPrime(it) }

    println("Numbers: $numbers")
    println("Are they prime?: $result")
}

/*
TODO: Function that checks if a number is prime
 */
fun esPrimo(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}

fun main() {
    val numeros = listOf(1, 2, 4, 7, 13, 9, 23)
    val resultado = numeros.map { esPrimo(it) }
    println(resultado)
}


fun isPrime(n: Int): Boolean {
    return true;
}fun main() {
    println("Ingresa los números separados por espacios:")


    val input = readLine()?.split(" ")?.mapNotNull { it.toIntOrNull() } ?: emptyList()


    val output = input.map { isPrime(it) }

    println("Salida: $output")
}

fun isPrime(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}
