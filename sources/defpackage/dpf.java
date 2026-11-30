package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class dpf {
    public static final zof a = new Object();
    public static final bpf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lqf.g(obj, j);
        if (list instanceof xof) {
            unmodifiableList = ((xof) list).zzd();
        } else if (!zof.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof upf) && (list instanceof iof)) {
                qmf qmfVar = (qmf) ((iof) list);
                boolean z = qmfVar.a;
                if (z && z) {
                    qmfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        lqf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
