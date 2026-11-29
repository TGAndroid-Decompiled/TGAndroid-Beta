package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class i1f {
    public static a1f a(Object obj, Object obj2) {
        a1f a1fVar = (a1f) obj;
        a1f a1fVar2 = (a1f) obj2;
        if (!a1fVar2.isEmpty()) {
            if (!a1fVar.a) {
                if (a1fVar.isEmpty()) {
                    a1fVar = new a1f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(a1fVar);
                    linkedHashMap.a = true;
                    a1fVar = linkedHashMap;
                }
            }
            a1fVar.c();
            if (!a1fVar2.isEmpty()) {
                a1fVar.putAll(a1fVar2);
            }
        }
        return a1fVar;
    }

    public static void b(Object obj, Object obj2) {
        a1f a1fVar = (a1f) obj;
        if (obj2 == null) {
            if (!a1fVar.isEmpty()) {
                Iterator it = a1fVar.entrySet().iterator();
                if (!it.hasNext()) {
                    return;
                }
                Map.Entry entry = (Map.Entry) it.next();
                entry.getKey();
                entry.getValue();
                throw new NoSuchMethodError();
            }
            return;
        }
        xjc.d();
    }
}
