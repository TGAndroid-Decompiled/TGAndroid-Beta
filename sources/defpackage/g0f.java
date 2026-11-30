package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class g0f {
    public static final q0f a = new Object();
    public static final e1f b = new Object();

    public abstract void a(uwe uweVar, uwe uweVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) p9f.l(obj, j);
        if (list instanceof l0f) {
            unmodifiableList = ((l0f) list).zze();
        } else if (!q0f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof e5f) && (list instanceof rye)) {
                rye ryeVar = (rye) list;
                if (ryeVar.zza()) {
                    ryeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        p9f.d(j, obj, unmodifiableList);
    }
}
