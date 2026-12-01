package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class o3f {
    public static g3f a(Object obj, Object obj2) {
        g3f g3fVar = (g3f) obj;
        g3f g3fVar2 = (g3f) obj2;
        if (!g3fVar2.isEmpty()) {
            if (!g3fVar.a) {
                if (g3fVar.isEmpty()) {
                    g3fVar = new g3f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(g3fVar);
                    linkedHashMap.a = true;
                    g3fVar = linkedHashMap;
                }
            }
            g3fVar.c();
            if (!g3fVar2.isEmpty()) {
                g3fVar.putAll(g3fVar2);
            }
        }
        return g3fVar;
    }

    public static void b(Object obj, Object obj2) {
        g3f g3fVar = (g3f) obj;
        if (obj2 == null) {
            if (!g3fVar.isEmpty()) {
                Iterator it = g3fVar.entrySet().iterator();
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
        hic.d();
    }
}
