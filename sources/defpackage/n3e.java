package defpackage;

import java.util.LinkedHashMap;
public final class n3e {
    public static a3e a(Object obj, Object obj2) {
        a3e a3eVar = (a3e) obj;
        a3e a3eVar2 = (a3e) obj2;
        if (!a3eVar2.isEmpty()) {
            if (!a3eVar.a) {
                if (a3eVar.isEmpty()) {
                    a3eVar = new a3e();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(a3eVar);
                    linkedHashMap.a = true;
                    a3eVar = linkedHashMap;
                }
            }
            a3eVar.b();
            if (!a3eVar2.isEmpty()) {
                a3eVar.putAll(a3eVar2);
            }
        }
        return a3eVar;
    }
}
