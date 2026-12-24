package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class in4 {
    public static final in4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static gn4 a(ola olaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(olaVar);
        if (obj != null) {
            return (gn4) obj;
        }
        nm4.g(olaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.nz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in4.b(nz2):java.lang.Object");
    }
}
