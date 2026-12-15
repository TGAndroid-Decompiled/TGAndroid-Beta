package defpackage;

import java.util.LinkedHashMap;
public final class r5e {
    public static e5e a(Object obj, Object obj2) {
        e5e e5eVar = (e5e) obj;
        e5e e5eVar2 = (e5e) obj2;
        if (!e5eVar2.isEmpty()) {
            if (!e5eVar.a) {
                if (e5eVar.isEmpty()) {
                    e5eVar = new e5e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(e5eVar);
                    linkedHashMap.a = true;
                    e5eVar = linkedHashMap;
                }
            }
            e5eVar.b();
            if (!e5eVar2.isEmpty()) {
                e5eVar.putAll(e5eVar2);
            }
        }
        return e5eVar;
    }
}
