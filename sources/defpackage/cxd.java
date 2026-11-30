package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class cxd extends zvd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(bsd bsdVar, bsd bsdVar2, long j) {
        ArrayList arrayList;
        List list = (List) b9e.l(j, bsdVar2);
        int size = list.size();
        List list2 = (List) b9e.l(j, bsdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof uvd) {
                list2 = new jvd(size);
            } else {
                list2 = new ArrayList(size);
            }
            b9e.d(j, bsdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof l8e) {
                l8e l8eVar = (l8e) list2;
                List jvdVar = new jvd(l8eVar.a.size() + size);
                jvdVar.addAll(l8eVar);
                arrayList = jvdVar;
            }
            b9e.d(j, bsdVar, arrayList);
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
        b9e.d(j, bsdVar, list);
    }
}
