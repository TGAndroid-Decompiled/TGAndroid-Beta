package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class e7f {
    public static w6f a(Object obj, Object obj2) {
        w6f w6fVar = (w6f) obj;
        w6f w6fVar2 = (w6f) obj2;
        if (!w6fVar2.isEmpty()) {
            if (!w6fVar.a) {
                if (w6fVar.isEmpty()) {
                    w6fVar = new w6f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(w6fVar);
                    linkedHashMap.a = true;
                    w6fVar = linkedHashMap;
                }
            }
            w6fVar.c();
            if (!w6fVar2.isEmpty()) {
                w6fVar.putAll(w6fVar2);
            }
        }
        return w6fVar;
    }

    public static void b(Object obj, Object obj2) {
        w6f w6fVar = (w6f) obj;
        if (obj2 == null) {
            if (!w6fVar.isEmpty()) {
                Iterator it = w6fVar.entrySet().iterator();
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
        ffc.d();
    }
}
