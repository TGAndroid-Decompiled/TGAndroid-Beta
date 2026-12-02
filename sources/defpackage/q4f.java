package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class q4f {
    public static i4f a(Object obj, Object obj2) {
        i4f i4fVar = (i4f) obj;
        i4f i4fVar2 = (i4f) obj2;
        if (!i4fVar2.isEmpty()) {
            if (!i4fVar.a) {
                if (i4fVar.isEmpty()) {
                    i4fVar = new i4f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(i4fVar);
                    linkedHashMap.a = true;
                    i4fVar = linkedHashMap;
                }
            }
            i4fVar.c();
            if (!i4fVar2.isEmpty()) {
                i4fVar.putAll(i4fVar2);
            }
        }
        return i4fVar;
    }

    public static void b(Object obj, Object obj2) {
        i4f i4fVar = (i4f) obj;
        if (obj2 == null) {
            if (!i4fVar.isEmpty()) {
                Iterator it = i4fVar.entrySet().iterator();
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
        rkc.c();
    }
}
