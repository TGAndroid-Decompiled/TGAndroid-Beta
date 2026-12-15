package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class c9f {
    public static u8f a(Object obj, Object obj2) {
        u8f u8fVar = (u8f) obj;
        u8f u8fVar2 = (u8f) obj2;
        if (!u8fVar2.isEmpty()) {
            if (!u8fVar.a) {
                if (u8fVar.isEmpty()) {
                    u8fVar = new u8f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(u8fVar);
                    linkedHashMap.a = true;
                    u8fVar = linkedHashMap;
                }
            }
            u8fVar.c();
            if (!u8fVar2.isEmpty()) {
                u8fVar.putAll(u8fVar2);
            }
        }
        return u8fVar;
    }

    public static void b(Object obj, Object obj2) {
        u8f u8fVar = (u8f) obj;
        if (obj2 == null) {
            if (!u8fVar.isEmpty()) {
                Iterator it = u8fVar.entrySet().iterator();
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
        rfc.e();
    }
}
