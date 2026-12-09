package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class p0e {
    public static final s1e a = new Object();
    public static final t1e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) qde.l(j, obj);
        if (list instanceof k0e) {
            unmodifiableList = ((k0e) list).g();
        } else if (s1e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        qde.d(j, obj, unmodifiableList);
    }

    public abstract void b(swd swdVar, swd swdVar2, long j);
}
