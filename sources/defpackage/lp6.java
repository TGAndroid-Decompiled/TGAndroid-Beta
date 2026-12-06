package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class lp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof dp6) {
            return ((dp6) map).a();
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

    public static Map c(e48... e48VarArr) {
        if (e48VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(e48VarArr.length));
            d(linkedHashMap, e48VarArr);
            return linkedHashMap;
        }
        return g54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, e48[] e48VarArr) {
        for (e48 e48Var : e48VarArr) {
            linkedHashMap.put(e48Var.a, e48Var.b);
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
                    e48 e48Var = (e48) obj;
                    linkedHashMap.put(e48Var.a, e48Var.b);
                }
                return linkedHashMap;
            }
            e48 e48Var2 = (e48) arrayList.get(0);
            e48Var2.getClass();
            Map singletonMap = Collections.singletonMap(e48Var2.a, e48Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return g54.a;
    }
}
