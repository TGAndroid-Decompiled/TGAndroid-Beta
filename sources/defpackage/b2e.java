package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class b2e {
    public static final d3e a = new Object();
    public static final e3e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bfe.l(j, obj);
        if (list instanceof w1e) {
            unmodifiableList = ((w1e) list).g();
        } else if (d3e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        bfe.d(j, obj, unmodifiableList);
    }

    public abstract void b(dyd dydVar, dyd dydVar2, long j);
}
