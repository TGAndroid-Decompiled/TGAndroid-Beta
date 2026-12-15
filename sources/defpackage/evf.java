package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class evf {
    public static final avf a = new Object();
    public static final cvf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) mwf.g(obj, j);
        if (list instanceof yuf) {
            unmodifiableList = ((yuf) list).zzd();
        } else if (!avf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof vvf) && (list instanceof juf)) {
                rsf rsfVar = (rsf) ((juf) list);
                boolean z = rsfVar.a;
                if (z && z) {
                    rsfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        mwf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
