package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class b4f {
    public static final l4f a = new Object();
    public static final z4f b = new Object();

    public abstract void a(p0f p0fVar, p0f p0fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) mdf.l(obj, j);
        if (list instanceof g4f) {
            unmodifiableList = ((g4f) list).zze();
        } else if (!l4f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof a9f) && (list instanceof m2f)) {
                m2f m2fVar = (m2f) list;
                if (m2fVar.zza()) {
                    m2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        mdf.d(j, obj, unmodifiableList);
    }
}
