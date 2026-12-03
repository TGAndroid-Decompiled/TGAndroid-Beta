package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class g2f {
    public static final q2f a = new Object();
    public static final e3f b = new Object();

    public abstract void a(uye uyeVar, uye uyeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) rbf.l(obj, j);
        if (list instanceof l2f) {
            unmodifiableList = ((l2f) list).zze();
        } else if (!q2f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof f7f) && (list instanceof r0f)) {
                r0f r0fVar = (r0f) list;
                if (r0fVar.zza()) {
                    r0fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        rbf.d(j, obj, unmodifiableList);
    }
}
