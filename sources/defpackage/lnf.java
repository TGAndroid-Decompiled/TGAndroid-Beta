package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class lnf {
    public static final hnf a = new Object();
    public static final jnf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) tof.g(obj, j);
        if (list instanceof fnf) {
            unmodifiableList = ((fnf) list).zzd();
        } else if (!hnf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof cof) && (list instanceof qmf)) {
                ykf ykfVar = (ykf) ((qmf) list);
                boolean z = ykfVar.a;
                if (z && z) {
                    ykfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        tof.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
