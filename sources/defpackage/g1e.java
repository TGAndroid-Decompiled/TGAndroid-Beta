package defpackage;

import java.util.LinkedHashMap;
public final class g1e {
    public static t0e a(Object obj, Object obj2) {
        t0e t0eVar = (t0e) obj;
        t0e t0eVar2 = (t0e) obj2;
        if (!t0eVar2.isEmpty()) {
            if (!t0eVar.a) {
                if (t0eVar.isEmpty()) {
                    t0eVar = new t0e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(t0eVar);
                    linkedHashMap.a = true;
                    t0eVar = linkedHashMap;
                }
            }
            t0eVar.b();
            if (!t0eVar2.isEmpty()) {
                t0eVar.putAll(t0eVar2);
            }
        }
        return t0eVar;
    }
}
