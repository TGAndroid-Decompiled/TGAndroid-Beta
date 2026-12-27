package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class ny6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof fy6) {
            return ((fy6) map).a();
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

    public static Map c(ge8... ge8VarArr) {
        if (ge8VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(ge8VarArr.length));
            d(linkedHashMap, ge8VarArr);
            return linkedHashMap;
        }
        return t94.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, ge8[] ge8VarArr) {
        for (ge8 ge8Var : ge8VarArr) {
            linkedHashMap.put(ge8Var.a, ge8Var.b);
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
                    ge8 ge8Var = (ge8) obj;
                    linkedHashMap.put(ge8Var.a, ge8Var.b);
                }
                return linkedHashMap;
            }
            ge8 ge8Var2 = (ge8) arrayList.get(0);
            ge8Var2.getClass();
            Map singletonMap = Collections.singletonMap(ge8Var2.a, ge8Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return t94.a;
    }
}
