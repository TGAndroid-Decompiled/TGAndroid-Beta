package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class vtg extends ssg {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(vog vogVar, vog vogVar2, long j) {
        ArrayList arrayList;
        List list = (List) s5h.l(j, vogVar2);
        int size = list.size();
        List list2 = (List) s5h.l(j, vogVar);
        if (list2.isEmpty()) {
            if (list2 instanceof osg) {
                list2 = new dsg(size);
            } else {
                list2 = new ArrayList(size);
            }
            s5h.d(j, vogVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof c5h) {
                c5h c5hVar = (c5h) list2;
                List dsgVar = new dsg(c5hVar.a.size() + size);
                dsgVar.addAll(c5hVar);
                arrayList = dsgVar;
            }
            s5h.d(j, vogVar, arrayList);
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        s5h.d(j, vogVar, list);
    }
}
