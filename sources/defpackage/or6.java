package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class or6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof gr6) {
            return ((gr6) map).a();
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

    public static Map c(g68... g68VarArr) {
        if (g68VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(g68VarArr.length));
            d(linkedHashMap, g68VarArr);
            return linkedHashMap;
        }
        return z54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, g68[] g68VarArr) {
        for (g68 g68Var : g68VarArr) {
            linkedHashMap.put(g68Var.a, g68Var.b);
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
                    g68 g68Var = (g68) obj;
                    linkedHashMap.put(g68Var.a, g68Var.b);
                }
                return linkedHashMap;
            }
            g68 g68Var2 = (g68) arrayList.get(0);
            g68Var2.getClass();
            Map singletonMap = Collections.singletonMap(g68Var2.a, g68Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return z54.a;
    }
}
