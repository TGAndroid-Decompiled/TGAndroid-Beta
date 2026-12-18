package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class jjf {
    public static bjf a(Object obj, Object obj2) {
        bjf bjfVar = (bjf) obj;
        bjf bjfVar2 = (bjf) obj2;
        if (!bjfVar2.isEmpty()) {
            if (!bjfVar.a) {
                if (bjfVar.isEmpty()) {
                    bjfVar = new bjf();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(bjfVar);
                    linkedHashMap.a = true;
                    bjfVar = linkedHashMap;
                }
            }
            bjfVar.c();
            if (!bjfVar2.isEmpty()) {
                bjfVar.putAll(bjfVar2);
            }
        }
        return bjfVar;
    }

    public static void b(Object obj, Object obj2) {
        bjf bjfVar = (bjf) obj;
        if (obj2 == null) {
            if (!bjfVar.isEmpty()) {
                Iterator it = bjfVar.entrySet().iterator();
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
        nhc.g();
    }
}
