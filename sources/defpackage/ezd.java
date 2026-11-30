package defpackage;

import java.util.LinkedHashMap;
public final class ezd {
    public static ryd a(Object obj, Object obj2) {
        ryd rydVar = (ryd) obj;
        ryd rydVar2 = (ryd) obj2;
        if (!rydVar2.isEmpty()) {
            if (!rydVar.a) {
                if (rydVar.isEmpty()) {
                    rydVar = new ryd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(rydVar);
                    linkedHashMap.a = true;
                    rydVar = linkedHashMap;
                }
            }
            rydVar.b();
            if (!rydVar2.isEmpty()) {
                rydVar.putAll(rydVar2);
            }
        }
        return rydVar;
    }
}
