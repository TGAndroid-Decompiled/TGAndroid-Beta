package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class m4f {
    public static final w4f a = new Object();
    public static final k5f b = new Object();

    public abstract void a(a1f a1fVar, a1f a1fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) xdf.l(obj, j);
        if (list instanceof r4f) {
            unmodifiableList = ((r4f) list).zze();
        } else if (!w4f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof l9f) && (list instanceof x2f)) {
                x2f x2fVar = (x2f) list;
                if (x2fVar.zza()) {
                    x2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        xdf.d(j, obj, unmodifiableList);
    }
}
