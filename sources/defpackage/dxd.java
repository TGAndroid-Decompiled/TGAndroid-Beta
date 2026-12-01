package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class dxd {
    public static final gyd a = new Object();
    public static final hyd b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) eae.l(j, obj);
        if (list instanceof ywd) {
            unmodifiableList = ((ywd) list).g();
        } else if (gyd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        eae.d(j, obj, unmodifiableList);
    }

    public abstract void b(gtd gtdVar, gtd gtdVar2, long j);
}
