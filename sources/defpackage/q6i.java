package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public final class q6i {
    public static i6i a(Object obj, Object obj2) {
        i6i i6iVar = (i6i) obj;
        i6i i6iVar2 = (i6i) obj2;
        if (!i6iVar2.isEmpty()) {
            if (!i6iVar.a) {
                if (i6iVar.isEmpty()) {
                    i6iVar = new i6i();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(i6iVar);
                    linkedHashMap.a = true;
                    i6iVar = linkedHashMap;
                }
            }
            i6iVar.c();
            if (!i6iVar2.isEmpty()) {
                i6iVar.putAll(i6iVar2);
            }
        }
        return i6iVar;
    }

    public static void b(Object obj, Object obj2) {
        i6i i6iVar = (i6i) obj;
        if (obj2 == null) {
            if (!i6iVar.isEmpty()) {
                Iterator it = i6iVar.entrySet().iterator();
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
        v8f.e();
    }
}
