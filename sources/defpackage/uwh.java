package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class uwh {
    public static final exh a = new Object();
    public static final sxh b = new Object();

    public abstract void a(ith ithVar, ith ithVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) d6i.l(obj, j);
        if (list instanceof zwh) {
            unmodifiableList = ((zwh) list).zze();
        } else if (!exh.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof s1i) && (list instanceof fvh)) {
                fvh fvhVar = (fvh) list;
                if (fvhVar.zza()) {
                    fvhVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        d6i.d(j, obj, unmodifiableList);
    }
}
