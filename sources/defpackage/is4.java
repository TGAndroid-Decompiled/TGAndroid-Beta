package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class is4 {
    public static final is4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static gs4 a(esa esaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(esaVar);
        if (obj != null) {
            return (gs4) obj;
        }
        hr4.e(esaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.v13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is4.b(v13):java.lang.Object");
    }
}
