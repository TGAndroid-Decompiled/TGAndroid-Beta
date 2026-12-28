package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ath {
    public static final kth a = new Object();
    public static final yth b = new Object();

    public abstract void a(oph ophVar, oph ophVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) k2i.l(obj, j);
        if (list instanceof fth) {
            unmodifiableList = ((fth) list).zze();
        } else if (!kth.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof ayh) && (list instanceof mrh)) {
                mrh mrhVar = (mrh) list;
                if (mrhVar.zza()) {
                    mrhVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        k2i.d(j, obj, unmodifiableList);
    }
}
