package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class t2h {
    public static final d3h a = new Object();
    public static final r3h b = new Object();

    public abstract void a(hzg hzgVar, hzg hzgVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) cch.l(obj, j);
        if (list instanceof y2h) {
            unmodifiableList = ((y2h) list).zze();
        } else if (!d3h.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof s7h) && (list instanceof e1h)) {
                e1h e1hVar = (e1h) list;
                if (e1hVar.zza()) {
                    e1hVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        cch.d(j, obj, unmodifiableList);
    }
}
