package defpackage;

import java.util.LinkedHashMap;
public final class u3e {
    public static h3e a(Object obj, Object obj2) {
        h3e h3eVar = (h3e) obj;
        h3e h3eVar2 = (h3e) obj2;
        if (!h3eVar2.isEmpty()) {
            if (!h3eVar.a) {
                if (h3eVar.isEmpty()) {
                    h3eVar = new h3e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(h3eVar);
                    linkedHashMap.a = true;
                    h3eVar = linkedHashMap;
                }
            }
            h3eVar.b();
            if (!h3eVar2.isEmpty()) {
                h3eVar.putAll(h3eVar2);
            }
        }
        return h3eVar;
    }
}
