package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ltf {
    public static final htf a = new Object();
    public static final jtf b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) tuf.g(obj, j);
        if (list instanceof ftf) {
            unmodifiableList = ((ftf) list).zzd();
        } else if (!htf.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof cuf) && (list instanceof qsf)) {
                yqf yqfVar = (yqf) ((qsf) list);
                boolean z = yqfVar.a;
                if (z && z) {
                    yqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        tuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
