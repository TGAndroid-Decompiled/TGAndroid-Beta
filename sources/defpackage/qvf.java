package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class qvf {
    public static final mvf a = new Object();
    public static final ovf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ywf.g(obj, j);
        if (list instanceof kvf) {
            unmodifiableList = ((kvf) list).zzd();
        } else if (!mvf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof hwf) && (list instanceof vuf)) {
                dtf dtfVar = (dtf) ((vuf) list);
                boolean z = dtfVar.a;
                if (z && z) {
                    dtfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        ywf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
