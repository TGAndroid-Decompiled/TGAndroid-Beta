package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ks4 {
    public static final ks4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static is4 a(eta etaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(etaVar);
        if (obj != null) {
            return (is4) obj;
        }
        jr4.f(etaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.x13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks4.b(x13):java.lang.Object");
    }
}
