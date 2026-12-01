package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ml4 {
    public static final ml4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static kl4 a(ffa ffaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ffaVar);
        if (obj != null) {
            return (kl4) obj;
        }
        kk4.g(ffaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml4.b(dy2):java.lang.Object");
    }
}
