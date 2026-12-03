package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class p4f {
    public static h4f a(Object obj, Object obj2) {
        h4f h4fVar = (h4f) obj;
        h4f h4fVar2 = (h4f) obj2;
        if (!h4fVar2.isEmpty()) {
            if (!h4fVar.a) {
                if (h4fVar.isEmpty()) {
                    h4fVar = new h4f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(h4fVar);
                    linkedHashMap.a = true;
                    h4fVar = linkedHashMap;
                }
            }
            h4fVar.c();
            if (!h4fVar2.isEmpty()) {
                h4fVar.putAll(h4fVar2);
            }
        }
        return h4fVar;
    }

    public static void b(Object obj, Object obj2) {
        h4f h4fVar = (h4f) obj;
        if (obj2 == null) {
            if (!h4fVar.isEmpty()) {
                Iterator it = h4fVar.entrySet().iterator();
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
        qkc.c();
    }
}
