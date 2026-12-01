package defpackage;

import java.util.LinkedHashMap;
public final class d0e {
    public static qzd a(Object obj, Object obj2) {
        qzd qzdVar = (qzd) obj;
        qzd qzdVar2 = (qzd) obj2;
        if (!qzdVar2.isEmpty()) {
            if (!qzdVar.a) {
                if (qzdVar.isEmpty()) {
                    qzdVar = new qzd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(qzdVar);
                    linkedHashMap.a = true;
                    qzdVar = linkedHashMap;
                }
            }
            qzdVar.b();
            if (!qzdVar2.isEmpty()) {
                qzdVar.putAll(qzdVar2);
            }
        }
        return qzdVar;
    }
}
