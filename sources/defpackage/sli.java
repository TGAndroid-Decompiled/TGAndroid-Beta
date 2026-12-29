package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class sli {
    public static final oli a = new Object();
    public static final qli b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ani.g(obj, j);
        if (list instanceof mli) {
            unmodifiableList = ((mli) list).zzd();
        } else if (!oli.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof jmi) && (list instanceof xki)) {
                fji fjiVar = (fji) ((xki) list);
                boolean z = fjiVar.a;
                if (z && z) {
                    fjiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        ani.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
