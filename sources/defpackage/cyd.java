package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class cyd {
    public static final fzd a = new Object();
    public static final gzd b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) cbe.l(j, obj);
        if (list instanceof xxd) {
            unmodifiableList = ((xxd) list).g();
        } else if (fzd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        cbe.d(j, obj, unmodifiableList);
    }

    public abstract void b(eud eudVar, eud eudVar2, long j);
}
