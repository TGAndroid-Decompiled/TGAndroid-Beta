package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class rq6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof jq6) {
            return ((jq6) map).a();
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

    public static Map c(b58... b58VarArr) {
        if (b58VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(b58VarArr.length));
            d(linkedHashMap, b58VarArr);
            return linkedHashMap;
        }
        return i54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, b58[] b58VarArr) {
        for (b58 b58Var : b58VarArr) {
            linkedHashMap.put(b58Var.a, b58Var.b);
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
                    b58 b58Var = (b58) obj;
                    linkedHashMap.put(b58Var.a, b58Var.b);
                }
                return linkedHashMap;
            }
            b58 b58Var2 = (b58) arrayList.get(0);
            b58Var2.getClass();
            Map singletonMap = Collections.singletonMap(b58Var2.a, b58Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return i54.a;
    }
}
