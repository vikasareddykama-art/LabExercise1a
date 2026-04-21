package demo;
//1a. Java program to demonstrate ArrayList and LinkedList operations

import java.util.*;

public class ListDemo {

 public static void main(String[] args) {

     // ===== ARRAYLIST =====
     ArrayList<String> arrayList = new ArrayList<>();

     System.out.println("---- ArrayList Operations ----");

     // 1. Add elements
     arrayList.add("Apple");
     arrayList.add("Banana");
     arrayList.add("Orange");
     System.out.println("After adding: " + arrayList);

     // 2. Add at specific index
     arrayList.add(1, "Mango");
     System.out.println("After adding at index 1: " + arrayList);

     // 3. Add multiple elements
     ArrayList<String> extra = new ArrayList<>();
     extra.add("Grapes");
     extra.add("Pineapple");
     arrayList.addAll(extra);
     System.out.println("After adding multiple: " + arrayList);

     // 4. Access element
     System.out.println("Element at index 2: " + arrayList.get(2));

     // 5. Update element
     arrayList.set(2, "Cherry");
     System.out.println("After update: " + arrayList);

     // 6. Remove element
     arrayList.remove("Banana");
     System.out.println("After removing Banana: " + arrayList);

     // 7. Search element
     System.out.println("Contains Apple? " + arrayList.contains("Apple"));

     // 8. Size
     System.out.println("Size: " + arrayList.size());

     // 9. Iteration (for-each)
     System.out.println("Iterating:");
     for (String item : arrayList) {
         System.out.println(item);
     }

     // 10. Iterator
     System.out.println("Using Iterator:");
     Iterator<String> it = arrayList.iterator();
     while (it.hasNext()) {
         System.out.println(it.next());
     }

     // 11. Sorting
     Collections.sort(arrayList);
     System.out.println("Sorted: " + arrayList);

     // 12. Sublist
     System.out.println("Sublist (1 to 3): " + arrayList.subList(1, 3));

     // 13. Clear
     arrayList.clear();
     System.out.println("After clear: " + arrayList);



     // ===== LINKEDLIST =====
     LinkedList<String> linkedList = new LinkedList<>();

     System.out.println("\n---- LinkedList Operations ----");

     // 1. Add elements
     linkedList.add("Apple");
     linkedList.add("Banana");
     linkedList.add("Orange");
     System.out.println("After adding: " + linkedList);

     // 2. Add at index
     linkedList.add(1, "Mango");
     System.out.println("After adding at index 1: " + linkedList);

     // 3. Add multiple elements
     linkedList.addAll(extra);
     System.out.println("After adding multiple: " + linkedList);

     // 4. Access
     System.out.println("Element at index 2: " + linkedList.get(2));

     // 5. Update
     linkedList.set(2, "Cherry");
     System.out.println("After update: " + linkedList);

     // 6. Remove
     linkedList.remove("Banana");
     System.out.println("After removing Banana: " + linkedList);

     // 7. Search
     System.out.println("Contains Apple? " + linkedList.contains("Apple"));

     // 8. Size
     System.out.println("Size: " + linkedList.size());

     // 9. Iteration
     System.out.println("Iterating:");
     for (String item : linkedList) {
         System.out.println(item);
     }

     // 10. Iterator
     System.out.println("Using Iterator:");
     Iterator<String> it2 = linkedList.iterator();
     while (it2.hasNext()) {
         System.out.println(it2.next());
     }

     // 11. Sorting
     Collections.sort(linkedList);
     System.out.println("Sorted: " + linkedList);

     // 12. Sublist
     System.out.println("Sublist (1 to 3): " + linkedList.subList(1, 3));

     // 13. Clear
     linkedList.clear();
     System.out.println("After clear: " + linkedList);
 }
}