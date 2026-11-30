package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class p2f {
    public static h2f a(Object obj, Object obj2) {
        h2f h2fVar = (h2f) obj;
        h2f h2fVar2 = (h2f) obj2;
        if (!h2fVar2.isEmpty()) {
            if (!h2fVar.a) {
                if (h2fVar.isEmpty()) {
                    h2fVar = new h2f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(h2fVar);
                    linkedHashMap.a = true;
                    h2fVar = linkedHashMap;
                }
            }
            h2fVar.c();
            if (!h2fVar2.isEmpty()) {
                h2fVar.putAll(h2fVar2);
            }
        }
        return h2fVar;
    }

    public static void b(Object obj, Object obj2) {
        h2f h2fVar = (h2f) obj;
        if (obj2 == null) {
            if (!h2fVar.isEmpty()) {
                Iterator it = h2fVar.entrySet().iterator();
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
        fhc.d();
    }
}
