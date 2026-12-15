package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class nr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof fr6) {
            return ((fr6) map).a();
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

    public static Map c(f68... f68VarArr) {
        if (f68VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(f68VarArr.length));
            d(linkedHashMap, f68VarArr);
            return linkedHashMap;
        }
        return y54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, f68[] f68VarArr) {
        for (f68 f68Var : f68VarArr) {
            linkedHashMap.put(f68Var.a, f68Var.b);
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
                    f68 f68Var = (f68) obj;
                    linkedHashMap.put(f68Var.a, f68Var.b);
                }
                return linkedHashMap;
            }
            f68 f68Var2 = (f68) arrayList.get(0);
            f68Var2.getClass();
            Map singletonMap = Collections.singletonMap(f68Var2.a, f68Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return y54.a;
    }
}
