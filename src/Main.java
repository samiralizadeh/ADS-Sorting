public class Main {

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        for(int i = 0; i < arr.length - 1; i++) {
            for(int j = 0; j < arr.length - 1 - i; j++) {
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Heap Sort
    public static void heapSort(int[] arr) {
        int n = arr.length;

        for(int i = n/2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for(int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int l = 2*i + 1;
        int r = 2*i + 2;

        if(l < n && arr[l] > arr[largest]) largest = l;
        if(r < n && arr[r] > arr[largest]) largest = r;

        if(largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    // Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        if(left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i = 0; i < n1; i++) L[i] = arr[left + i];
        for(int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while(i < n1 && j < n2) {
            if(L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while(i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while(j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Quick Sort
    public static void quickSort(int[] arr, int low, int high) {
        if(low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for(int j = low; j < high; j++) {
            if(arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Linear Search
    public static int linearSearch(int[] arr, int x) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == x) return i;
        }
        return -1;
    }

    // Binary Search
    public static int binarySearch(int[] arr, int x) {
        int left = 0;
        int right = arr.length - 1;

        while(left <= right) {
            int mid = (left + right) / 2;

            if(arr[mid] == x) return mid;
            if(arr[mid] < x) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    public static void printArray(int[] arr) {
        for(int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr1 = {10, 9, 4, 5, 1};
        bubbleSort(arr1);
        printArray(arr1);

        int[] arr2 = {10, 9, 4, 5, 1};
        heapSort(arr2);
        printArray(arr2);

        int[] arr3 = {10, 9, 4, 5, 1};
        mergeSort(arr3, 0, arr3.length - 1);
        printArray(arr3);

        int[] arr4 = {10, 9, 4, 5, 1};
        quickSort(arr4, 0, arr4.length - 1);
        printArray(arr4);

        int[] arr5 = {1, 4, 5, 9, 10};
        System.out.println(linearSearch(arr5, 5));
        System.out.println(binarySearch(arr5, 5));
    }
}