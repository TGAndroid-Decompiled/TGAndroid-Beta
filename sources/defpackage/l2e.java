package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class l2e {
    public static final n3e a = new Object();
    public static final o3e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lfe.l(j, obj);
        if (list instanceof g2e) {
            unmodifiableList = ((g2e) list).g();
        } else if (n3e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        lfe.d(j, obj, unmodifiableList);
    }

    public abstract void b(nyd nydVar, nyd nydVar2, long j);
}
