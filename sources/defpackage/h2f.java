package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class h2f {
    public static final r2f a = new Object();
    public static final f3f b = new Object();

    public abstract void a(vye vyeVar, vye vyeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) sbf.l(obj, j);
        if (list instanceof m2f) {
            unmodifiableList = ((m2f) list).zze();
        } else if (!r2f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof g7f) && (list instanceof s0f)) {
                s0f s0fVar = (s0f) list;
                if (s0fVar.zza()) {
                    s0fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        sbf.d(j, obj, unmodifiableList);
    }
}
