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

    public static Map c(w18... w18VarArr) {
        if (w18VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(w18VarArr.length));
            d(linkedHashMap, w18VarArr);
            return linkedHashMap;
        }
        return g44.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, w18[] w18VarArr) {
        for (w18 w18Var : w18VarArr) {
            linkedHashMap.put(w18Var.a, w18Var.b);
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
                    w18 w18Var = (w18) obj;
                    linkedHashMap.put(w18Var.a, w18Var.b);
                }
                return linkedHashMap;
            }
            w18 w18Var2 = (w18) arrayList.get(0);
            w18Var2.getClass();
            Map singletonMap = Collections.singletonMap(w18Var2.a, w18Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return g44.a;
    }
}
