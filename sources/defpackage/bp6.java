package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class bp6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof vo6) {
            return ((vo6) map).a();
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

    public static Map c(u38... u38VarArr) {
        if (u38VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(u38VarArr.length));
            d(linkedHashMap, u38VarArr);
            return linkedHashMap;
        }
        return g44.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, u38[] u38VarArr) {
        for (u38 u38Var : u38VarArr) {
            linkedHashMap.put(u38Var.a, u38Var.b);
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
                    u38 u38Var = (u38) obj;
                    linkedHashMap.put(u38Var.a, u38Var.b);
                }
                return linkedHashMap;
            }
            u38 u38Var2 = (u38) arrayList.get(0);
            u38Var2.getClass();
            Map singletonMap = Collections.singletonMap(u38Var2.a, u38Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return g44.a;
    }
}
