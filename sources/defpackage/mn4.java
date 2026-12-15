package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class mn4 {
    public static final mn4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static kn4 a(pja pjaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(pjaVar);
        if (obj != null) {
            return (kn4) obj;
        }
        lm4.h(pjaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn4.b(qz2):java.lang.Object");
    }
}
