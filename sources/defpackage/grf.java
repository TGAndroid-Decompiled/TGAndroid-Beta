package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class grf {
    public static final crf a = new Object();
    public static final erf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) osf.g(obj, j);
        if (list instanceof arf) {
            unmodifiableList = ((arf) list).zzd();
        } else if (!crf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof xrf) && (list instanceof lqf)) {
                tof tofVar = (tof) ((lqf) list);
                boolean z = tofVar.a;
                if (z && z) {
                    tofVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        osf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
