package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class a9f {
    public static s8f a(Object obj, Object obj2) {
        s8f s8fVar = (s8f) obj;
        s8f s8fVar2 = (s8f) obj2;
        if (!s8fVar2.isEmpty()) {
            if (!s8fVar.a) {
                if (s8fVar.isEmpty()) {
                    s8fVar = new s8f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(s8fVar);
                    linkedHashMap.a = true;
                    s8fVar = linkedHashMap;
                }
            }
            s8fVar.c();
            if (!s8fVar2.isEmpty()) {
                s8fVar.putAll(s8fVar2);
            }
        }
        return s8fVar;
    }

    public static void b(Object obj, Object obj2) {
        s8f s8fVar = (s8f) obj;
        if (obj2 == null) {
            if (!s8fVar.isEmpty()) {
                Iterator it = s8fVar.entrySet().iterator();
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
        pfc.e();
    }
}
