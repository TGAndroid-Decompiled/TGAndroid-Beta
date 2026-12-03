package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class vo6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof no6) {
            return ((no6) map).a();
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

    public static Map c(q28... q28VarArr) {
        if (q28VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(q28VarArr.length));
            d(linkedHashMap, q28VarArr);
            return linkedHashMap;
        }
        return c54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, q28[] q28VarArr) {
        for (q28 q28Var : q28VarArr) {
            linkedHashMap.put(q28Var.a, q28Var.b);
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
                    q28 q28Var = (q28) obj;
                    linkedHashMap.put(q28Var.a, q28Var.b);
                }
                return linkedHashMap;
            }
            q28 q28Var2 = (q28) arrayList.get(0);
            q28Var2.getClass();
            Map singletonMap = Collections.singletonMap(q28Var2.a, q28Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return c54.a;
    }
}
