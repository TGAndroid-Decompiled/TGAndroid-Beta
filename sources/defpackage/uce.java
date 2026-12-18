package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class uce {
    public static final wde a = new Object();
    public static final xde b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) vpe.l(j, obj);
        if (list instanceof pce) {
            unmodifiableList = ((pce) list).i();
        } else if (wde.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        vpe.d(j, obj, unmodifiableList);
    }

    public abstract void b(x8e x8eVar, x8e x8eVar2, long j);
}
