package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class nkf {
    public static fkf a(Object obj, Object obj2) {
        fkf fkfVar = (fkf) obj;
        fkf fkfVar2 = (fkf) obj2;
        if (!fkfVar2.isEmpty()) {
            if (!fkfVar.a) {
                if (fkfVar.isEmpty()) {
                    fkfVar = new fkf();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(fkfVar);
                    linkedHashMap.a = true;
                    fkfVar = linkedHashMap;
                }
            }
            fkfVar.c();
            if (!fkfVar2.isEmpty()) {
                fkfVar.putAll(fkfVar2);
            }
        }
        return fkfVar;
    }

    public static void b(Object obj, Object obj2) {
        fkf fkfVar = (fkf) obj;
        if (obj2 == null) {
            if (!fkfVar.isEmpty()) {
                Iterator it = fkfVar.entrySet().iterator();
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
        qac.n();
    }
}
