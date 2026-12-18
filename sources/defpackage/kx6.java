package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class kx6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof cx6) {
            return ((cx6) map).a();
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

    public static Map c(wc8... wc8VarArr) {
        if (wc8VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(wc8VarArr.length));
            d(linkedHashMap, wc8VarArr);
            return linkedHashMap;
        }
        return s84.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, wc8[] wc8VarArr) {
        for (wc8 wc8Var : wc8VarArr) {
            linkedHashMap.put(wc8Var.a, wc8Var.b);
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
                    wc8 wc8Var = (wc8) obj;
                    linkedHashMap.put(wc8Var.a, wc8Var.b);
                }
                return linkedHashMap;
            }
            wc8 wc8Var2 = (wc8) arrayList.get(0);
            wc8Var2.getClass();
            Map singletonMap = Collections.singletonMap(wc8Var2.a, wc8Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return s84.a;
    }
}
