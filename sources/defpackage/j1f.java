package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class j1f {
    public static final t1f a = new Object();
    public static final h2f b = new Object();

    public abstract void a(xxe xxeVar, xxe xxeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) saf.l(obj, j);
        if (list instanceof o1f) {
            unmodifiableList = ((o1f) list).zze();
        } else if (!t1f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof h6f) && (list instanceof uze)) {
                uze uzeVar = (uze) list;
                if (uzeVar.zza()) {
                    uzeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        saf.d(j, obj, unmodifiableList);
    }
}
