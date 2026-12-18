package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class er4 {
    public static final er4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static cr4 a(nra nraVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(nraVar);
        if (obj != null) {
            return (cr4) obj;
        }
        cq4.f(nraVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.v03 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er4.b(v03):java.lang.Object");
    }
}
