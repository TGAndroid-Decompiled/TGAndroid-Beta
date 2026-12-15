package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ovf {
    public static final kvf a = new Object();
    public static final mvf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) wwf.g(obj, j);
        if (list instanceof ivf) {
            unmodifiableList = ((ivf) list).zzd();
        } else if (!kvf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof fwf) && (list instanceof tuf)) {
                btf btfVar = (btf) ((tuf) list);
                boolean z = btfVar.a;
                if (z && z) {
                    btfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        wwf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
