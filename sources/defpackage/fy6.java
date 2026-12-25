package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class fy6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof xx6) {
            return ((xx6) map).a();
        }
        Object obj2 = map.get(obj);
        if (obj2 == null && !map.containsKey(obj)) {
            throw new NoSuchElementException("Key " + obj + " is missing in the map.");
        }
        return obj2;
    }

    public static int b(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map c(ld8... ld8VarArr) {
        if (ld8VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(ld8VarArr.length));
            d(linkedHashMap, ld8VarArr);
            return linkedHashMap;
        }
        return x94.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, ld8[] ld8VarArr) {
        for (ld8 ld8Var : ld8VarArr) {
            linkedHashMap.put(ld8Var.a, ld8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            int i = 0;
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ld8 ld8Var = (ld8) obj;
                    linkedHashMap.put(ld8Var.a, ld8Var.b);
                }
                return linkedHashMap;
            }
            ld8 ld8Var2 = (ld8) arrayList.get(0);
            ld8Var2.getClass();
            Map singletonMap = Collections.singletonMap(ld8Var2.a, ld8Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return x94.a;
    }
}
