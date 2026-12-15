package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class t6f {
    public static final d7f a = new Object();
    public static final r7f b = new Object();

    public abstract void a(h3f h3fVar, h3f h3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) dgf.l(obj, j);
        if (list instanceof y6f) {
            unmodifiableList = ((y6f) list).zze();
        } else if (!d7f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof sbf) && (list instanceof e5f)) {
                e5f e5fVar = (e5f) list;
                if (e5fVar.zza()) {
                    e5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        dgf.d(j, obj, unmodifiableList);
    }
}
