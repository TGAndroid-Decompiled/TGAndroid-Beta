package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class g6f {
    public static y5f a(Object obj, Object obj2) {
        y5f y5fVar = (y5f) obj;
        y5f y5fVar2 = (y5f) obj2;
        if (!y5fVar2.isEmpty()) {
            if (!y5fVar.a) {
                if (y5fVar.isEmpty()) {
                    y5fVar = new y5f();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(y5fVar);
                    linkedHashMap.a = true;
                    y5fVar = linkedHashMap;
                }
            }
            y5fVar.c();
            if (!y5fVar2.isEmpty()) {
                y5fVar.putAll(y5fVar2);
            }
        }
        return y5fVar;
    }

    public static void b(Object obj, Object obj2) {
        y5f y5fVar = (y5f) obj;
        if (obj2 == null) {
            if (!y5fVar.isEmpty()) {
                Iterator it = y5fVar.entrySet().iterator();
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
        ucc.d();
    }
}
