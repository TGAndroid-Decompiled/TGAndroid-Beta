package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class p2e {
    public static final r3e a = new Object();
    public static final s3e b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) pfe.l(j, obj);
        if (list instanceof k2e) {
            unmodifiableList = ((k2e) list).g();
        } else if (r3e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        pfe.d(j, obj, unmodifiableList);
    }

    public abstract void b(ryd rydVar, ryd rydVar2, long j);
}
