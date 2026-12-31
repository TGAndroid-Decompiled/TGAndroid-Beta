package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class dti {
    public static final zsi a = new Object();
    public static final bti b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lui.g(obj, j);
        if (list instanceof xsi) {
            unmodifiableList = ((xsi) list).zzd();
        } else if (!zsi.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof uti) && (list instanceof isi)) {
                qqi qqiVar = (qqi) ((isi) list);
                boolean z = qqiVar.a;
                if (z && z) {
                    qqiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        lui.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
