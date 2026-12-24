package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class ss6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof ks6) {
            return ((ks6) map).a();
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

    public static Map c(z78... z78VarArr) {
        if (z78VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(z78VarArr.length));
            d(linkedHashMap, z78VarArr);
            return linkedHashMap;
        }
        return x54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, z78[] z78VarArr) {
        for (z78 z78Var : z78VarArr) {
            linkedHashMap.put(z78Var.a, z78Var.b);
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
                    z78 z78Var = (z78) obj;
                    linkedHashMap.put(z78Var.a, z78Var.b);
                }
                return linkedHashMap;
            }
            z78 z78Var2 = (z78) arrayList.get(0);
            z78Var2.getClass();
            Map singletonMap = Collections.singletonMap(z78Var2.a, z78Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return x54.a;
    }
}
