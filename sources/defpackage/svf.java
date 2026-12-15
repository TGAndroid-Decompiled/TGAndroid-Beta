package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class svf {
    public static final ovf a = new Object();
    public static final qvf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) axf.g(obj, j);
        if (list instanceof mvf) {
            unmodifiableList = ((mvf) list).zzd();
        } else if (!ovf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof jwf) && (list instanceof xuf)) {
                ftf ftfVar = (ftf) ((xuf) list);
                boolean z = ftfVar.a;
                if (z && z) {
                    ftfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        axf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
