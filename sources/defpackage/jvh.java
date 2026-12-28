package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class jvh {
    public static bvh a(Object obj, Object obj2) {
        bvh bvhVar = (bvh) obj;
        bvh bvhVar2 = (bvh) obj2;
        if (!bvhVar2.isEmpty()) {
            if (!bvhVar.a) {
                if (bvhVar.isEmpty()) {
                    bvhVar = new bvh();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(bvhVar);
                    linkedHashMap.a = true;
                    bvhVar = linkedHashMap;
                }
            }
            bvhVar.c();
            if (!bvhVar2.isEmpty()) {
                bvhVar.putAll(bvhVar2);
            }
        }
        return bvhVar;
    }

    public static void b(Object obj, Object obj2) {
        bvh bvhVar = (bvh) obj;
        if (obj2 == null) {
            if (!bvhVar.isEmpty()) {
                Iterator it = bvhVar.entrySet().iterator();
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
        wte.g();
    }
}
