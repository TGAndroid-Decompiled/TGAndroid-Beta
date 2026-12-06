package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class sm4 {
    public static final sm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static qm4 a(nha nhaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(nhaVar);
        if (obj != null) {
            return (qm4) obj;
        }
        ql4.g(nhaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.bz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm4.b(bz2):java.lang.Object");
    }
}
