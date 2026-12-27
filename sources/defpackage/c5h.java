package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class c5h {
    public static u4h a(Object obj, Object obj2) {
        u4h u4hVar = (u4h) obj;
        u4h u4hVar2 = (u4h) obj2;
        if (!u4hVar2.isEmpty()) {
            if (!u4hVar.a) {
                if (u4hVar.isEmpty()) {
                    u4hVar = new u4h();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(u4hVar);
                    linkedHashMap.a = true;
                    u4hVar = linkedHashMap;
                }
            }
            u4hVar.c();
            if (!u4hVar2.isEmpty()) {
                u4hVar.putAll(u4hVar2);
            }
        }
        return u4hVar;
    }

    public static void b(Object obj, Object obj2) {
        u4h u4hVar = (u4h) obj;
        if (obj2 == null) {
            if (!u4hVar.isEmpty()) {
                Iterator it = u4hVar.entrySet().iterator();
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
        zwd.f();
    }
}
