package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class szd {
    public static final v0e a = new Object();
    public static final w0e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) sce.l(j, obj);
        if (list instanceof nzd) {
            unmodifiableList = ((nzd) list).g();
        } else if (v0e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        sce.d(j, obj, unmodifiableList);
    }

    public abstract void b(uvd uvdVar, uvd uvdVar2, long j);
}
