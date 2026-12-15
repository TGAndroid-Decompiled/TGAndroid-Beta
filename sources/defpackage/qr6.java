package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class qr6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof ir6) {
            return ((ir6) map).a();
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

    public static Map c(i68... i68VarArr) {
        if (i68VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(i68VarArr.length));
            d(linkedHashMap, i68VarArr);
            return linkedHashMap;
        }
        return z54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, i68[] i68VarArr) {
        for (i68 i68Var : i68VarArr) {
            linkedHashMap.put(i68Var.a, i68Var.b);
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
                    i68 i68Var = (i68) obj;
                    linkedHashMap.put(i68Var.a, i68Var.b);
                }
                return linkedHashMap;
            }
            i68 i68Var2 = (i68) arrayList.get(0);
            i68Var2.getClass();
            Map singletonMap = Collections.singletonMap(i68Var2.a, i68Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return z54.a;
    }
}
