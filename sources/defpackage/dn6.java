package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class dn6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof vm6) {
            return ((vm6) map).a();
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

    public static Map c(v08... v08VarArr) {
        if (v08VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(v08VarArr.length));
            d(linkedHashMap, v08VarArr);
            return linkedHashMap;
        }
        return k34.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, v08[] v08VarArr) {
        for (v08 v08Var : v08VarArr) {
            linkedHashMap.put(v08Var.a, v08Var.b);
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
                    v08 v08Var = (v08) obj;
                    linkedHashMap.put(v08Var.a, v08Var.b);
                }
                return linkedHashMap;
            }
            v08 v08Var2 = (v08) arrayList.get(0);
            v08Var2.getClass();
            Map singletonMap = Collections.singletonMap(v08Var2.a, v08Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return k34.a;
    }
}
