package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ho4 {
    public static final ho4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static fo4 a(ika ikaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(ikaVar);
        if (obj != null) {
            return (fo4) obj;
        }
        gn4.f(ikaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho4.b(wy2):java.lang.Object");
    }
}
