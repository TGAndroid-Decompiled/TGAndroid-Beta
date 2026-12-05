package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class fp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof xo6) {
            return ((xo6) map).a();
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

    public static Map c(y38... y38VarArr) {
        if (y38VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(y38VarArr.length));
            d(linkedHashMap, y38VarArr);
            return linkedHashMap;
        }
        return c54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, y38[] y38VarArr) {
        for (y38 y38Var : y38VarArr) {
            linkedHashMap.put(y38Var.a, y38Var.b);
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
                    y38 y38Var = (y38) obj;
                    linkedHashMap.put(y38Var.a, y38Var.b);
                }
                return linkedHashMap;
            }
            y38 y38Var2 = (y38) arrayList.get(0);
            y38Var2.getClass();
            Map singletonMap = Collections.singletonMap(y38Var2.a, y38Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return c54.a;
    }
}
