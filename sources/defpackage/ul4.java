package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ul4 {
    public static final ul4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static sl4 a(aea aeaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(aeaVar);
        if (obj != null) {
            return (sl4) obj;
        }
        tk4.f(aeaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.hx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.b(hx2):java.lang.Object");
    }
}
