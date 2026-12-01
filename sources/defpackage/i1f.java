package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class i1f {
    public static final s1f a = new Object();
    public static final g2f b = new Object();

    public abstract void a(wxe wxeVar, wxe wxeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) raf.l(obj, j);
        if (list instanceof n1f) {
            unmodifiableList = ((n1f) list).zze();
        } else if (!s1f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof g6f) && (list instanceof tze)) {
                tze tzeVar = (tze) list;
                if (tzeVar.zza()) {
                    tzeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        raf.d(j, obj, unmodifiableList);
    }
}
