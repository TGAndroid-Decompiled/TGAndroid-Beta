package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class gqf {
    public static final cqf a = new Object();
    public static final eqf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) orf.g(obj, j);
        if (list instanceof aqf) {
            unmodifiableList = ((aqf) list).zzd();
        } else if (!cqf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof xqf) && (list instanceof lpf)) {
                tnf tnfVar = (tnf) ((lpf) list);
                boolean z = tnfVar.a;
                if (z && z) {
                    tnfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        orf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
