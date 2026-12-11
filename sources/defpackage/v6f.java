package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class v6f {
    public static n6f a(Object obj, Object obj2) {
        n6f n6fVar = (n6f) obj;
        n6f n6fVar2 = (n6f) obj2;
        if (!n6fVar2.isEmpty()) {
            if (!n6fVar.a) {
                if (n6fVar.isEmpty()) {
                    n6fVar = new n6f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(n6fVar);
                    linkedHashMap.a = true;
                    n6fVar = linkedHashMap;
                }
            }
            n6fVar.c();
            if (!n6fVar2.isEmpty()) {
                n6fVar.putAll(n6fVar2);
            }
        }
        return n6fVar;
    }

    public static void b(Object obj, Object obj2) {
        n6f n6fVar = (n6f) obj;
        if (obj2 == null) {
            if (!n6fVar.isEmpty()) {
                Iterator it = n6fVar.entrySet().iterator();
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
        odc.d();
    }
}
