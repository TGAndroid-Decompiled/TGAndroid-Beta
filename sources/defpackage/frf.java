package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class frf {
    public static final brf a = new Object();
    public static final drf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nsf.g(obj, j);
        if (list instanceof zqf) {
            unmodifiableList = ((zqf) list).zzd();
        } else if (!brf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof wrf) && (list instanceof kqf)) {
                sof sofVar = (sof) ((kqf) list);
                boolean z = sofVar.a;
                if (z && z) {
                    sofVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        nsf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
