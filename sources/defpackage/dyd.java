package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class dyd {
    public static final gzd a = new Object();
    public static final hzd b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) dbe.l(j, obj);
        if (list instanceof yxd) {
            unmodifiableList = ((yxd) list).g();
        } else if (gzd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        dbe.d(j, obj, unmodifiableList);
    }

    public abstract void b(fud fudVar, fud fudVar2, long j);
}
