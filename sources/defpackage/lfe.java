package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class lfe {
    public static final nge a = new Object();
    public static final oge b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) kse.l(j, obj);
        if (list instanceof gfe) {
            unmodifiableList = ((gfe) list).j();
        } else if (nge.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        kse.d(j, obj, unmodifiableList);
    }

    public abstract void b(mbe mbeVar, mbe mbeVar2, long j);
}
