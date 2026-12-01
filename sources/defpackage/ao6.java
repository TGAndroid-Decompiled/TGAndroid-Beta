package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class ao6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof sn6) {
            return ((sn6) map).a();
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

    public static Map c(a28... a28VarArr) {
        if (a28VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(a28VarArr.length));
            d(linkedHashMap, a28VarArr);
            return linkedHashMap;
        }
        return g44.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, a28[] a28VarArr) {
        for (a28 a28Var : a28VarArr) {
            linkedHashMap.put(a28Var.a, a28Var.b);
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
                    a28 a28Var = (a28) obj;
                    linkedHashMap.put(a28Var.a, a28Var.b);
                }
                return linkedHashMap;
            }
            a28 a28Var2 = (a28) arrayList.get(0);
            a28Var2.getClass();
            Map singletonMap = Collections.singletonMap(a28Var2.a, a28Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return g44.a;
    }
}
