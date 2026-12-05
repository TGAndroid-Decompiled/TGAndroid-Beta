package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class usf {
    public static final qsf a = new Object();
    public static final ssf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) cuf.g(obj, j);
        if (list instanceof osf) {
            unmodifiableList = ((osf) list).zzd();
        } else if (!qsf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof ltf) && (list instanceof zrf)) {
                hqf hqfVar = (hqf) ((zrf) list);
                boolean z = hqfVar.a;
                if (z && z) {
                    hqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        cuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
