package defpackage;

import java.util.LinkedHashMap;
public final class t5e {
    public static g5e a(Object obj, Object obj2) {
        g5e g5eVar = (g5e) obj;
        g5e g5eVar2 = (g5e) obj2;
        if (!g5eVar2.isEmpty()) {
            if (!g5eVar.a) {
                if (g5eVar.isEmpty()) {
                    g5eVar = new g5e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(g5eVar);
                    linkedHashMap.a = true;
                    g5eVar = linkedHashMap;
                }
            }
            g5eVar.b();
            if (!g5eVar2.isEmpty()) {
                g5eVar.putAll(g5eVar2);
            }
        }
        return g5eVar;
    }
}
