package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class r3f {
    public static j3f a(Object obj, Object obj2) {
        j3f j3fVar = (j3f) obj;
        j3f j3fVar2 = (j3f) obj2;
        if (!j3fVar2.isEmpty()) {
            if (!j3fVar.a) {
                if (j3fVar.isEmpty()) {
                    j3fVar = new j3f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(j3fVar);
                    linkedHashMap.a = true;
                    j3fVar = linkedHashMap;
                }
            }
            j3fVar.c();
            if (!j3fVar2.isEmpty()) {
                j3fVar.putAll(j3fVar2);
            }
        }
        return j3fVar;
    }

    public static void b(Object obj, Object obj2) {
        j3f j3fVar = (j3f) obj;
        if (obj2 == null) {
            if (!j3fVar.isEmpty()) {
                Iterator it = j3fVar.entrySet().iterator();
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
        kic.d();
    }
}
