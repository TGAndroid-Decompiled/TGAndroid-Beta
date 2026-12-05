package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class qm4 {
    public static final qm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static om4 a(cha chaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(chaVar);
        if (obj != null) {
            return (om4) obj;
        }
        ol4.g(chaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm4.b(wy2):java.lang.Object");
    }
}
