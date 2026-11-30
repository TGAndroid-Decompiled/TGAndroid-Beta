package defpackage;

import java.util.LinkedHashMap;
public final class lxd {
    public static ywd a(Object obj, Object obj2) {
        ywd ywdVar = (ywd) obj;
        ywd ywdVar2 = (ywd) obj2;
        if (!ywdVar2.isEmpty()) {
            if (!ywdVar.a) {
                if (ywdVar.isEmpty()) {
                    ywdVar = new ywd();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(ywdVar);
                    linkedHashMap.a = true;
                    ywdVar = linkedHashMap;
                }
            }
            ywdVar.b();
            if (!ywdVar2.isEmpty()) {
                ywdVar.putAll(ywdVar2);
            }
        }
        return ywdVar;
    }
}
