package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class fqf {
    public static final bqf a = new Object();
    public static final dqf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nrf.g(obj, j);
        if (list instanceof zpf) {
            unmodifiableList = ((zpf) list).zzd();
        } else if (!bqf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof wqf) && (list instanceof kpf)) {
                snf snfVar = (snf) ((kpf) list);
                boolean z = snfVar.a;
                if (z && z) {
                    snfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        nrf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
