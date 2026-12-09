package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ttf {
    public static final ptf a = new Object();
    public static final rtf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bvf.g(obj, j);
        if (list instanceof ntf) {
            unmodifiableList = ((ntf) list).zzd();
        } else if (!ptf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof kuf) && (list instanceof ysf)) {
                grf grfVar = (grf) ((ysf) list);
                boolean z = grfVar.a;
                if (z && z) {
                    grfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        bvf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
