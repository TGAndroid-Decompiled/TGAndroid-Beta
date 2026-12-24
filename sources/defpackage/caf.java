package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class caf {
    public static final maf a = new Object();
    public static final abf b = new Object();

    public abstract void a(q6f q6fVar, q6f q6fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) mjf.l(obj, j);
        if (list instanceof haf) {
            unmodifiableList = ((haf) list).zze();
        } else if (!maf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof bff) && (list instanceof n8f)) {
                n8f n8fVar = (n8f) list;
                if (n8fVar.zza()) {
                    n8fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        mjf.d(j, obj, unmodifiableList);
    }
}
