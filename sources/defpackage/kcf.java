package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class kcf {
    public static ccf a(Object obj, Object obj2) {
        ccf ccfVar = (ccf) obj;
        ccf ccfVar2 = (ccf) obj2;
        if (!ccfVar2.isEmpty()) {
            if (!ccfVar.a) {
                if (ccfVar.isEmpty()) {
                    ccfVar = new ccf();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(ccfVar);
                    linkedHashMap.a = true;
                    ccfVar = linkedHashMap;
                }
            }
            ccfVar.c();
            if (!ccfVar2.isEmpty()) {
                ccfVar.putAll(ccfVar2);
            }
        }
        return ccfVar;
    }

    public static void b(Object obj, Object obj2) {
        ccf ccfVar = (ccf) obj;
        if (obj2 == null) {
            if (!ccfVar.isEmpty()) {
                Iterator it = ccfVar.entrySet().iterator();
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
        gic.e();
    }
}
