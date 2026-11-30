package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class kk4 {
    public static final kk4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static ik4 a(vca vcaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(vcaVar);
        if (obj != null) {
            return (ik4) obj;
        }
        uj4.i(vcaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.ix2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.b(ix2):java.lang.Object");
    }
}
