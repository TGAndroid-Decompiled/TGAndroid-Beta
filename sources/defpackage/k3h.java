package defpackage;

import java.util.LinkedHashMap;
public final class k3h {
    public static x2h a(Object obj, Object obj2) {
        x2h x2hVar = (x2h) obj;
        x2h x2hVar2 = (x2h) obj2;
        if (!x2hVar2.isEmpty()) {
            if (!x2hVar.a) {
                if (x2hVar.isEmpty()) {
                    x2hVar = new x2h();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(x2hVar);
                    linkedHashMap.a = true;
                    x2hVar = linkedHashMap;
                }
            }
            x2hVar.b();
            if (!x2hVar2.isEmpty()) {
                x2hVar.putAll(x2hVar2);
            }
        }
        return x2hVar;
    }
}
