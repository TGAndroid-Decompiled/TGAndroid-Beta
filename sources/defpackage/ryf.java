package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ryf {
    public static final tzf a = new Object();
    public static final uzf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) qbg.l(j, obj);
        if (list instanceof myf) {
            unmodifiableList = ((myf) list).j();
        } else if (tzf.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        qbg.d(j, obj, unmodifiableList);
    }

    public abstract void b(uuf uufVar, uuf uufVar2, long j);
}
