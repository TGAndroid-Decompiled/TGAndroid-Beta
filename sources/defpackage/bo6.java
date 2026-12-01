package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class bo6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof tn6) {
            return ((tn6) map).a();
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

    public static Map c(z18... z18VarArr) {
        if (z18VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(z18VarArr.length));
            d(linkedHashMap, z18VarArr);
            return linkedHashMap;
        }
        return h44.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, z18[] z18VarArr) {
        for (z18 z18Var : z18VarArr) {
            linkedHashMap.put(z18Var.a, z18Var.b);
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
                    z18 z18Var = (z18) obj;
                    linkedHashMap.put(z18Var.a, z18Var.b);
                }
                return linkedHashMap;
            }
            z18 z18Var2 = (z18) arrayList.get(0);
            z18Var2.getClass();
            Map singletonMap = Collections.singletonMap(z18Var2.a, z18Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return h44.a;
    }
}
