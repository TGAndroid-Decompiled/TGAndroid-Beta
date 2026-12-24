package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class k8g {
    public static final g8g a = new Object();
    public static final i8g b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) s9g.g(obj, j);
        if (list instanceof e8g) {
            unmodifiableList = ((e8g) list).zzd();
        } else if (!g8g.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof b9g) && (list instanceof p7g)) {
                x5g x5gVar = (x5g) ((p7g) list);
                boolean z = x5gVar.a;
                if (z && z) {
                    x5gVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        s9g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
