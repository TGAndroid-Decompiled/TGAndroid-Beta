package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class vm4 {
    public static final vm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static tm4 a(aia aiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(aiaVar);
        if (obj != null) {
            return (tm4) obj;
        }
        ul4.g(aiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.dz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm4.b(dz2):java.lang.Object");
    }
}
