package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class k6f {
    public static c6f a(Object obj, Object obj2) {
        c6f c6fVar = (c6f) obj;
        c6f c6fVar2 = (c6f) obj2;
        if (!c6fVar2.isEmpty()) {
            if (!c6fVar.a) {
                if (c6fVar.isEmpty()) {
                    c6fVar = new c6f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(c6fVar);
                    linkedHashMap.a = true;
                    c6fVar = linkedHashMap;
                }
            }
            c6fVar.c();
            if (!c6fVar2.isEmpty()) {
                c6fVar.putAll(c6fVar2);
            }
        }
        return c6fVar;
    }

    public static void b(Object obj, Object obj2) {
        c6f c6fVar = (c6f) obj;
        if (obj2 == null) {
            if (!c6fVar.isEmpty()) {
                Iterator it = c6fVar.entrySet().iterator();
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
        lec.d();
    }
}
