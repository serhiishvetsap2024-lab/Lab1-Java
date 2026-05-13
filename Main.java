public class Main {
    public static void main(String[] args) {

        System.out.println("Завдання 1");

        int a = 10;
        int b = 5;
        int c = 2;
        int d = 4;
        int e = 8;
        int f = 3;
        int g = 6;
        int h = 7;
        int i = 9;
        int j = 1;

        int sum = a + b + c + d + e + f + g + h + i + j;
        int difference = a - b - c - d - e - f - g - h - i - j;
        int multiplication = a * b * c * d * e * f * g * h * i * j;
        double division = (double) a / b / c / d / e / f / g / h / i / j;

        System.out.println("Сума: " + sum);
        System.out.println("Різниця: " + difference);
        System.out.println("Добуток: " + multiplication);
        System.out.println("Ділення: " + division);


        System.out.println("\nЗавдання 2");

        String word1 = "Я";
        String word2 = "вивчаю";
        String word3 = "мову";
        String word4 = "Java";
        String word5 = "та";
        String word6 = "створюю";
        String word7 = "свою";
        String word8 = "першу";
        String word9 = "просту";
        String word10 = "лабораторну";
        String word11 = "роботу";

        System.out.println(word1 + " " + word2 + " " + word3 + " " + word4 + " " +
                word5 + " " + word6 + " " + word7 + " " + word8 + " " +
                word9 + " " + word10 + " " + word11 + ".");


        System.out.println("\nЗавдання 3");

        User user1 = new User(1, 18, "Сергій", "Швець", 70.5, 1.75);
        User user2 = new User(2, 19, "Іван", "Коваль", 80.0, 1.82);
        User user3 = new User(3, 20, "Петро", "Мельник", 75.3, 1.78);
        User user4 = new User(4, 21, "Олег", "Бондар", 68.7, 1.70);
        User user5 = new User(5, 22, "Андрій", "Ткач", 90.2, 1.85);
        User user6 = new User(6, 18, "Богдан", "Савчук", 72.4, 1.76);
        User user7 = new User(7, 19, "Роман", "Лисенко", 66.8, 1.69);
        User user8 = new User(8, 20, "Максим", "Гнатюк", 84.1, 1.80);
        User user9 = new User(9, 21, "Дмитро", "Кравець", 77.6, 1.74);
        User user10 = new User(10, 19, "Андрій", "Ходус", 122.2222, 1.85);

        int totalAge = user1.age + user2.age + user3.age + user4.age + user5.age +
                user6.age + user7.age + user8.age + user9.age + user10.age;

        double totalWeight = user1.weight + user2.weight + user3.weight + user4.weight + user5.weight +
                user6.weight + user7.weight + user8.weight + user9.weight + user10.weight;

        double totalHeight = user1.height + user2.height + user3.height + user4.height + user5.height +
                user6.height + user7.height + user8.height + user9.height + user10.height;

        System.out.println("Сума віку користувачів: " + totalAge);
        System.out.println("Сума ваги користувачів: " + totalWeight);
        System.out.println("Сума зросту користувачів: " + totalHeight);


        System.out.println("\nЗавдання 4");

        Car car1 = new Car(120, 1.6, "Volkswagen", "Golf", 2015, "Black", 9000);
        Car car2 = new Car(150, 2.0, "BMW", "320i", 2017, "White", 15000);
        Car car3 = new Car(110, 1.5, "Toyota", "Corolla", 2016, "Silver", 10000);
        Car car4 = new Car(95, 1.4, "Skoda", "Fabia", 2014, "Blue", 7000);
        Car car5 = new Car(180, 2.5, "Audi", "A4", 2018, "Gray", 18000);
        Car car6 = new Car(105, 1.6, "Renault", "Megane", 2013, "Red", 6500);
        Car car7 = new Car(140, 1.8, "Ford", "Focus", 2016, "Green", 8500);
        Car car8 = new Car(200, 3.0, "Mercedes", "C-Class", 2019, "Black", 25000);
        Car car9 = new Car(130, 1.7, "Hyundai", "Elantra", 2017, "White", 11000);
        Car car10 = new Car(160, 2.2, "Mazda", "6", 2018, "Blue", 14000);

        double totalEngineVolume = car1.engineVolume + car2.engineVolume + car3.engineVolume +
                car4.engineVolume + car5.engineVolume + car6.engineVolume + car7.engineVolume +
                car8.engineVolume + car9.engineVolume + car10.engineVolume;

        int totalHorsePower = car1.horsePower + car2.horsePower + car3.horsePower +
                car4.horsePower + car5.horsePower + car6.horsePower + car7.horsePower +
                car8.horsePower + car9.horsePower + car10.horsePower;

        System.out.println("Сума об'ємів двигунів: " + totalEngineVolume);
        System.out.println("Сума потужностей автомобілів: " + totalHorsePower);


        System.out.println("\nЗавдання 5");

        int number = 412;

        int hundreds = number / 100;
        int tens = number / 10 % 10;
        int ones = number % 10;

        int reversedNumber = ones * 100 + tens * 10 + hundreds;

        System.out.println("Початкове число: " + number);
        System.out.println("Реверснуте число: " + reversedNumber);
    }
}