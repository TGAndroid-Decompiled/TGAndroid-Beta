package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class nye {
    public static final xye a = new Object();
    public static final lze b = new Object();

    public abstract void a(bve bveVar, bve bveVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) x7f.l(obj, j);
        if (list instanceof sye) {
            unmodifiableList = ((sye) list).zze();
        } else if (!xye.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof m3f) && (list instanceof ywe)) {
                ywe yweVar = (ywe) list;
                if (yweVar.zza()) {
                    yweVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        x7f.d(j, obj, unmodifiableList);
    }
}
