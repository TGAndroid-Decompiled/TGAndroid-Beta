package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class cqf {
    public static final ypf a = new Object();
    public static final aqf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) krf.g(obj, j);
        if (list instanceof wpf) {
            unmodifiableList = ((wpf) list).zzd();
        } else if (!ypf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof tqf) && (list instanceof hpf)) {
                pnf pnfVar = (pnf) ((hpf) list);
                boolean z = pnfVar.a;
                if (z && z) {
                    pnfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        krf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
