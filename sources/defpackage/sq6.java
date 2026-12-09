package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class sq6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof kq6) {
            return ((kq6) map).a();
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

    public static Map c(m58... m58VarArr) {
        if (m58VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(m58VarArr.length));
            d(linkedHashMap, m58VarArr);
            return linkedHashMap;
        }
        return k54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, m58[] m58VarArr) {
        for (m58 m58Var : m58VarArr) {
            linkedHashMap.put(m58Var.a, m58Var.b);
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
                    m58 m58Var = (m58) obj;
                    linkedHashMap.put(m58Var.a, m58Var.b);
                }
                return linkedHashMap;
            }
            m58 m58Var2 = (m58) arrayList.get(0);
            m58Var2.getClass();
            Map singletonMap = Collections.singletonMap(m58Var2.a, m58Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return k54.a;
    }
}
