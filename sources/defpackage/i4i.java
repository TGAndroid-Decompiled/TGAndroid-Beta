package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class i4i {
    public static final s4i a = new Object();
    public static final g5i b = new Object();

    public abstract void a(w0i w0iVar, w0i w0iVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) rdi.l(obj, j);
        if (list instanceof n4i) {
            unmodifiableList = ((n4i) list).zze();
        } else if (!s4i.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof h9i) && (list instanceof u2i)) {
                u2i u2iVar = (u2i) list;
                if (u2iVar.zza()) {
                    u2iVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        rdi.d(j, obj, unmodifiableList);
    }
}
