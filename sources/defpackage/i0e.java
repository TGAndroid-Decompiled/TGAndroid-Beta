package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class i0e {
    public static final l1e a = new Object();
    public static final m1e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) jde.l(j, obj);
        if (list instanceof d0e) {
            unmodifiableList = ((d0e) list).g();
        } else if (l1e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        jde.d(j, obj, unmodifiableList);
    }

    public abstract void b(lwd lwdVar, lwd lwdVar2, long j);
}
