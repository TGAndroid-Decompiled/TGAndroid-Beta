package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class jn4 {
    public static final jn4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static hn4 a(lja ljaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ljaVar);
        if (obj != null) {
            return (hn4) obj;
        }
        im4.h(ljaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn4.b(qz2):java.lang.Object");
    }
}
