package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class hm4 {
    public static final hm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static fm4 a(vfa vfaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(vfaVar);
        if (obj != null) {
            return (fm4) obj;
        }
        el4.g(vfaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm4.b(xy2):java.lang.Object");
    }
}
