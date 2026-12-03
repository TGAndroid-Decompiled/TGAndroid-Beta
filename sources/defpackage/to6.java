package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class to6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof lo6) {
            return ((lo6) map).a();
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

    public static Map c(p28... p28VarArr) {
        if (p28VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(p28VarArr.length));
            d(linkedHashMap, p28VarArr);
            return linkedHashMap;
        }
        return b54.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, p28[] p28VarArr) {
        for (p28 p28Var : p28VarArr) {
            linkedHashMap.put(p28Var.a, p28Var.b);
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
                    p28 p28Var = (p28) obj;
                    linkedHashMap.put(p28Var.a, p28Var.b);
                }
                return linkedHashMap;
            }
            p28 p28Var2 = (p28) arrayList.get(0);
            p28Var2.getClass();
            Map singletonMap = Collections.singletonMap(p28Var2.a, p28Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return b54.a;
    }
}
