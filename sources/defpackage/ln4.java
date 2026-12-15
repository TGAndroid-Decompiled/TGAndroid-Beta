package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ln4 {
    public static final ln4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static jn4 a(oja ojaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ojaVar);
        if (obj != null) {
            return (jn4) obj;
        }
        km4.h(ojaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln4.b(qz2):java.lang.Object");
    }
}
