package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class pr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof hr6) {
            return ((hr6) map).a();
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

    public static Map c(m68... m68VarArr) {
        if (m68VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(m68VarArr.length));
            d(linkedHashMap, m68VarArr);
            return linkedHashMap;
        }
        return d64.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, m68[] m68VarArr) {
        for (m68 m68Var : m68VarArr) {
            linkedHashMap.put(m68Var.a, m68Var.b);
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
                    m68 m68Var = (m68) obj;
                    linkedHashMap.put(m68Var.a, m68Var.b);
                }
                return linkedHashMap;
            }
            m68 m68Var2 = (m68) arrayList.get(0);
            m68Var2.getClass();
            Map singletonMap = Collections.singletonMap(m68Var2.a, m68Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return d64.a;
    }
}
