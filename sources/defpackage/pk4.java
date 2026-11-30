package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class pk4 {
    public static final pk4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static nk4 a(bea beaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(beaVar);
        if (obj != null) {
            return (nk4) obj;
        }
        oj4.g(beaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.kx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk4.b(kx2):java.lang.Object");
    }
}
