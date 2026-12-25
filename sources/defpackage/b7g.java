package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class b7g {
    public static final x6g a = new Object();
    public static final z6g b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) j8g.g(obj, j);
        if (list instanceof v6g) {
            unmodifiableList = ((v6g) list).zzd();
        } else if (!x6g.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof s7g) && (list instanceof g6g)) {
                o4g o4gVar = (o4g) ((g6g) list);
                boolean z = o4gVar.a;
                if (z && z) {
                    o4gVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        j8g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
