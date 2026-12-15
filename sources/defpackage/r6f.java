package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class r6f {
    public static final b7f a = new Object();
    public static final p7f b = new Object();

    public abstract void a(f3f f3fVar, f3f f3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bgf.l(obj, j);
        if (list instanceof w6f) {
            unmodifiableList = ((w6f) list).zze();
        } else if (!b7f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof qbf) && (list instanceof c5f)) {
                c5f c5fVar = (c5f) list;
                if (c5fVar.zza()) {
                    c5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        bgf.d(j, obj, unmodifiableList);
    }
}
