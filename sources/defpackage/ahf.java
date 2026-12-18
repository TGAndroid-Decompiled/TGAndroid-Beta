package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ahf {
    public static final khf a = new Object();
    public static final yhf b = new Object();

    public abstract void a(odf odfVar, odf odfVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) jqf.l(obj, j);
        if (list instanceof fhf) {
            unmodifiableList = ((fhf) list).zze();
        } else if (!khf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof ylf) && (list instanceof lff)) {
                lff lffVar = (lff) list;
                if (lffVar.zza()) {
                    lffVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        jqf.d(j, obj, unmodifiableList);
    }
}
