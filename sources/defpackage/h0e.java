package defpackage;

import java.util.LinkedHashMap;
public final class h0e {
    public static uzd a(Object obj, Object obj2) {
        uzd uzdVar = (uzd) obj;
        uzd uzdVar2 = (uzd) obj2;
        if (!uzdVar2.isEmpty()) {
            if (!uzdVar.a) {
                if (uzdVar.isEmpty()) {
                    uzdVar = new uzd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(uzdVar);
                    linkedHashMap.a = true;
                    uzdVar = linkedHashMap;
                }
            }
            uzdVar.b();
            if (!uzdVar2.isEmpty()) {
                uzdVar.putAll(uzdVar2);
            }
        }
        return uzdVar;
    }
}
