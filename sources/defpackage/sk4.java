package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class sk4 {
    public static final sk4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static qk4 a(bda bdaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(bdaVar);
        if (obj != null) {
            return (qk4) obj;
        }
        qj4.h(bdaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.fy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk4.b(fy2):java.lang.Object");
    }
}
