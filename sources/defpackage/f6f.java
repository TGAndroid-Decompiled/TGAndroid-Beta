package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class f6f {
    public static final p6f a = new Object();
    public static final d7f b = new Object();

    public abstract void a(t2f t2fVar, t2f t2fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) pff.l(obj, j);
        if (list instanceof k6f) {
            unmodifiableList = ((k6f) list).zze();
        } else if (!p6f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof ebf) && (list instanceof q4f)) {
                q4f q4fVar = (q4f) list;
                if (q4fVar.zza()) {
                    q4fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        pff.d(j, obj, unmodifiableList);
    }
}
