package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class s3f {
    public static k3f a(Object obj, Object obj2) {
        k3f k3fVar = (k3f) obj;
        k3f k3fVar2 = (k3f) obj2;
        if (!k3fVar2.isEmpty()) {
            if (!k3fVar.a) {
                if (k3fVar.isEmpty()) {
                    k3fVar = new k3f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(k3fVar);
                    linkedHashMap.a = true;
                    k3fVar = linkedHashMap;
                }
            }
            k3fVar.c();
            if (!k3fVar2.isEmpty()) {
                k3fVar.putAll(k3fVar2);
            }
        }
        return k3fVar;
    }

    public static void b(Object obj, Object obj2) {
        k3f k3fVar = (k3f) obj;
        if (obj2 == null) {
            if (!k3fVar.isEmpty()) {
                Iterator it = k3fVar.entrySet().iterator();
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
        nic.d();
    }
}
