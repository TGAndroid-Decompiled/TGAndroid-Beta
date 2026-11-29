package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class um6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof mm6) {
            return ((mm6) map).a();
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

    public static Map c(a08... a08VarArr) {
        if (a08VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(a08VarArr.length));
            d(linkedHashMap, a08VarArr);
            return linkedHashMap;
        }
        return d44.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, a08[] a08VarArr) {
        for (a08 a08Var : a08VarArr) {
            linkedHashMap.put(a08Var.a, a08Var.b);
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
                    a08 a08Var = (a08) obj;
                    linkedHashMap.put(a08Var.a, a08Var.b);
                }
                return linkedHashMap;
            }
            a08 a08Var2 = (a08) arrayList.get(0);
            a08Var2.getClass();
            Map singletonMap = Collections.singletonMap(a08Var2.a, a08Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return d44.a;
    }
}
