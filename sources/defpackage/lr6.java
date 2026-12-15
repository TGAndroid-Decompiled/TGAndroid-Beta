package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class lr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof dr6) {
            return ((dr6) map).a();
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

    public static Map c(c68... c68VarArr) {
        if (c68VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(c68VarArr.length));
            d(linkedHashMap, c68VarArr);
            return linkedHashMap;
        }
        return w54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, c68[] c68VarArr) {
        for (c68 c68Var : c68VarArr) {
            linkedHashMap.put(c68Var.a, c68Var.b);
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
                    c68 c68Var = (c68) obj;
                    linkedHashMap.put(c68Var.a, c68Var.b);
                }
                return linkedHashMap;
            }
            c68 c68Var2 = (c68) arrayList.get(0);
            c68Var2.getClass();
            Map singletonMap = Collections.singletonMap(c68Var2.a, c68Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return w54.a;
    }
}
