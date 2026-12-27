package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class cs4 {
    public static final cs4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static as4 a(wsa wsaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(wsaVar);
        if (obj != null) {
            return (as4) obj;
        }
        ar4.f(wsaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.p13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs4.b(p13):java.lang.Object");
    }
}
