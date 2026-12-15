package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class n2e {
    public static final p3e a = new Object();
    public static final q3e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nfe.l(j, obj);
        if (list instanceof i2e) {
            unmodifiableList = ((i2e) list).g();
        } else if (p3e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        nfe.d(j, obj, unmodifiableList);
    }

    public abstract void b(pyd pydVar, pyd pydVar2, long j);
}
