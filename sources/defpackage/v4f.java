package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class v4f {
    public static final f5f a = new Object();
    public static final t5f b = new Object();

    public abstract void a(j1f j1fVar, j1f j1fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) fef.l(obj, j);
        if (list instanceof a5f) {
            unmodifiableList = ((a5f) list).zze();
        } else if (!f5f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof u9f) && (list instanceof g3f)) {
                g3f g3fVar = (g3f) list;
                if (g3fVar.zza()) {
                    g3fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        fef.d(j, obj, unmodifiableList);
    }
}
