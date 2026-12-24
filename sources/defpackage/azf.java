package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class azf {
    public static final wyf a = new Object();
    public static final yyf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) i0g.g(obj, j);
        if (list instanceof uyf) {
            unmodifiableList = ((uyf) list).zzd();
        } else if (!wyf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof rzf) && (list instanceof fyf)) {
                nwf nwfVar = (nwf) ((fyf) list);
                boolean z = nwfVar.a;
                if (z && z) {
                    nwfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        i0g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
