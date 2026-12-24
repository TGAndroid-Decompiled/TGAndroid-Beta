package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class lcf {
    public static dcf a(Object obj, Object obj2) {
        dcf dcfVar = (dcf) obj;
        dcf dcfVar2 = (dcf) obj2;
        if (!dcfVar2.isEmpty()) {
            if (!dcfVar.a) {
                if (dcfVar.isEmpty()) {
                    dcfVar = new dcf();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(dcfVar);
                    linkedHashMap.a = true;
                    dcfVar = linkedHashMap;
                }
            }
            dcfVar.c();
            if (!dcfVar2.isEmpty()) {
                dcfVar.putAll(dcfVar2);
            }
        }
        return dcfVar;
    }

    public static void b(Object obj, Object obj2) {
        dcf dcfVar = (dcf) obj;
        if (obj2 == null) {
            if (!dcfVar.isEmpty()) {
                Iterator it = dcfVar.entrySet().iterator();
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
        xhc.e();
    }
}
