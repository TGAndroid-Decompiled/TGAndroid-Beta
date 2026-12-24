package defpackage;

import java.util.LinkedHashMap;
public final class b9e {
    public static o8e a(Object obj, Object obj2) {
        o8e o8eVar = (o8e) obj;
        o8e o8eVar2 = (o8e) obj2;
        if (!o8eVar2.isEmpty()) {
            if (!o8eVar.a) {
                if (o8eVar.isEmpty()) {
                    o8eVar = new o8e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(o8eVar);
                    linkedHashMap.a = true;
                    o8eVar = linkedHashMap;
                }
            }
            o8eVar.b();
            if (!o8eVar2.isEmpty()) {
                o8eVar.putAll(o8eVar2);
            }
        }
        return o8eVar;
    }
}
