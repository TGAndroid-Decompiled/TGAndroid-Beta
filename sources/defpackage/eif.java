package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class eif {
    public static final oif a = new Object();
    public static final cjf b = new Object();

    public abstract void a(sef sefVar, sef sefVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nrf.l(obj, j);
        if (list instanceof jif) {
            unmodifiableList = ((jif) list).zze();
        } else if (!oif.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof dnf) && (list instanceof pgf)) {
                pgf pgfVar = (pgf) list;
                if (pgfVar.zza()) {
                    pgfVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        nrf.d(j, obj, unmodifiableList);
    }
}
