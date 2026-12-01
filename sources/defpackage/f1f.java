package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class f1f {
    public static final p1f a = new Object();
    public static final d2f b = new Object();

    public abstract void a(txe txeVar, txe txeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) oaf.l(obj, j);
        if (list instanceof k1f) {
            unmodifiableList = ((k1f) list).zze();
        } else if (!p1f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof d6f) && (list instanceof qze)) {
                qze qzeVar = (qze) list;
                if (qzeVar.zza()) {
                    qzeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        oaf.d(j, obj, unmodifiableList);
    }
}
