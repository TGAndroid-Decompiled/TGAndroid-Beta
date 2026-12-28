package defpackage;

import java.util.LinkedHashMap;
public final class bsg {
    public static org a(Object obj, Object obj2) {
        org orgVar = (org) obj;
        org orgVar2 = (org) obj2;
        if (!orgVar2.isEmpty()) {
            if (!orgVar.a) {
                if (orgVar.isEmpty()) {
                    orgVar = new org();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(orgVar);
                    linkedHashMap.a = true;
                    orgVar = linkedHashMap;
                }
            }
            orgVar.b();
            if (!orgVar2.isEmpty()) {
                orgVar.putAll(orgVar2);
            }
        }
        return orgVar;
    }
}
