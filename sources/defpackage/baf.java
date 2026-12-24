package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class baf {
    public static final laf a = new Object();
    public static final zaf b = new Object();

    public abstract void a(p6f p6fVar, p6f p6fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ljf.l(obj, j);
        if (list instanceof gaf) {
            unmodifiableList = ((gaf) list).zze();
        } else if (!laf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof aff) && (list instanceof m8f)) {
                m8f m8fVar = (m8f) list;
                if (m8fVar.zza()) {
                    m8fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        ljf.d(j, obj, unmodifiableList);
    }
}
