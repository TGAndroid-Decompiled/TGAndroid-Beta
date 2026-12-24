package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class njf {
    public static final xjf a = new Object();
    public static final lkf b = new Object();

    public abstract void a(bgf bgfVar, bgf bgfVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) wsf.l(obj, j);
        if (list instanceof sjf) {
            unmodifiableList = ((sjf) list).zze();
        } else if (!xjf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof lof) && (list instanceof yhf)) {
                yhf yhfVar = (yhf) list;
                if (yhfVar.zza()) {
                    yhfVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        wsf.d(j, obj, unmodifiableList);
    }
}
