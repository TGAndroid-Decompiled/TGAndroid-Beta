package defpackage;

import java.util.LinkedHashMap;
public final class h1e {
    public static u0e a(Object obj, Object obj2) {
        u0e u0eVar = (u0e) obj;
        u0e u0eVar2 = (u0e) obj2;
        if (!u0eVar2.isEmpty()) {
            if (!u0eVar.a) {
                if (u0eVar.isEmpty()) {
                    u0eVar = new u0e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(u0eVar);
                    linkedHashMap.a = true;
                    u0eVar = linkedHashMap;
                }
            }
            u0eVar.b();
            if (!u0eVar2.isEmpty()) {
                u0eVar.putAll(u0eVar2);
            }
        }
        return u0eVar;
    }
}
