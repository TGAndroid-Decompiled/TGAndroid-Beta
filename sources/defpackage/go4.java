package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class go4 {
    public static final go4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static eo4 a(oia oiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(oiaVar);
        if (obj != null) {
            return (eo4) obj;
        }
        fn4.e(oiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.uy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go4.b(uy2):java.lang.Object");
    }
}
