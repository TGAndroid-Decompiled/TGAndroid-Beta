package defpackage;

import java.util.LinkedHashMap;
public final class u1g {
    public static h1g a(Object obj, Object obj2) {
        h1g h1gVar = (h1g) obj;
        h1g h1gVar2 = (h1g) obj2;
        if (!h1gVar2.isEmpty()) {
            if (!h1gVar.a) {
                if (h1gVar.isEmpty()) {
                    h1gVar = new h1g();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(h1gVar);
                    linkedHashMap.a = true;
                    h1gVar = linkedHashMap;
                }
            }
            h1gVar.b();
            if (!h1gVar2.isEmpty()) {
                h1gVar.putAll(h1gVar2);
            }
        }
        return h1gVar;
    }
}
