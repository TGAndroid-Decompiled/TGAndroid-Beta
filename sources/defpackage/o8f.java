package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class o8f {
    public static g8f a(Object obj, Object obj2) {
        g8f g8fVar = (g8f) obj;
        g8f g8fVar2 = (g8f) obj2;
        if (!g8fVar2.isEmpty()) {
            if (!g8fVar.a) {
                if (g8fVar.isEmpty()) {
                    g8fVar = new g8f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(g8fVar);
                    linkedHashMap.a = true;
                    g8fVar = linkedHashMap;
                }
            }
            g8fVar.c();
            if (!g8fVar2.isEmpty()) {
                g8fVar.putAll(g8fVar2);
            }
        }
        return g8fVar;
    }

    public static void b(Object obj, Object obj2) {
        g8f g8fVar = (g8f) obj;
        if (obj2 == null) {
            if (!g8fVar.isEmpty()) {
                Iterator it = g8fVar.entrySet().iterator();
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
        gfc.e();
    }
}
