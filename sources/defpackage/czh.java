package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class czh {
    public static uyh a(Object obj, Object obj2) {
        uyh uyhVar = (uyh) obj;
        uyh uyhVar2 = (uyh) obj2;
        if (!uyhVar2.isEmpty()) {
            if (!uyhVar.a) {
                if (uyhVar.isEmpty()) {
                    uyhVar = new uyh();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(uyhVar);
                    linkedHashMap.a = true;
                    uyhVar = linkedHashMap;
                }
            }
            uyhVar.c();
            if (!uyhVar2.isEmpty()) {
                uyhVar.putAll(uyhVar2);
            }
        }
        return uyhVar;
    }

    public static void b(Object obj, Object obj2) {
        uyh uyhVar = (uyh) obj;
        if (obj2 == null) {
            if (!uyhVar.isEmpty()) {
                Iterator it = uyhVar.entrySet().iterator();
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
        cze.e();
    }
}
