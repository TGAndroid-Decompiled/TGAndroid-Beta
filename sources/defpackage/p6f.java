package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class p6f {
    public static final z6f a = new Object();
    public static final n7f b = new Object();

    public abstract void a(d3f d3fVar, d3f d3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zff.l(obj, j);
        if (list instanceof u6f) {
            unmodifiableList = ((u6f) list).zze();
        } else if (!z6f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof obf) && (list instanceof a5f)) {
                a5f a5fVar = (a5f) list;
                if (a5fVar.zza()) {
                    a5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        zff.d(j, obj, unmodifiableList);
    }
}
