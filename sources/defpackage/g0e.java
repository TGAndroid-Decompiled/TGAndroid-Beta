package defpackage;

import java.util.LinkedHashMap;
public final class g0e {
    public static tzd a(Object obj, Object obj2) {
        tzd tzdVar = (tzd) obj;
        tzd tzdVar2 = (tzd) obj2;
        if (!tzdVar2.isEmpty()) {
            if (!tzdVar.a) {
                if (tzdVar.isEmpty()) {
                    tzdVar = new tzd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(tzdVar);
                    linkedHashMap.a = true;
                    tzdVar = linkedHashMap;
                }
            }
            tzdVar.b();
            if (!tzdVar2.isEmpty()) {
                tzdVar.putAll(tzdVar2);
            }
        }
        return tzdVar;
    }
}
