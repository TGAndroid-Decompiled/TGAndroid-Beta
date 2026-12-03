package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class gm4 {
    public static final gm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static em4 a(ufa ufaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ufaVar);
        if (obj != null) {
            return (em4) obj;
        }
        dl4.g(ufaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm4.b(wy2):java.lang.Object");
    }
}
