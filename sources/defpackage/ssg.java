package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class ssg {
    public static final vtg a = new Object();
    public static final wtg b = new Object();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) s5h.l(j, obj);
        if (list instanceof osg) {
            unmodifiableList = ((osg) list).j();
        } else if (vtg.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        s5h.d(j, obj, unmodifiableList);
    }

    public abstract void b(vog vogVar, vog vogVar2, long j);
}
