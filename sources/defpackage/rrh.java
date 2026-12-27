package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class rrh {
    public static final nrh a = new Object();
    public static final prh b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zsh.g(obj, j);
        if (list instanceof lrh) {
            unmodifiableList = ((lrh) list).zzd();
        } else if (!nrh.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof ish) && (list instanceof wqh)) {
                dph dphVar = (dph) ((wqh) list);
                boolean z = dphVar.a;
                if (z && z) {
                    dphVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        zsh.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
