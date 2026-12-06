package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class atf {
    public static final wsf a = new Object();
    public static final ysf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) iuf.g(obj, j);
        if (list instanceof usf) {
            unmodifiableList = ((usf) list).zzd();
        } else if (!wsf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof rtf) && (list instanceof fsf)) {
                nqf nqfVar = (nqf) ((fsf) list);
                boolean z = nqfVar.a;
                if (z && z) {
                    nqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        iuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
