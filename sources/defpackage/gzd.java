package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class gzd extends dyd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(fud fudVar, fud fudVar2, long j) {
        ArrayList arrayList;
        List list = (List) dbe.l(j, fudVar2);
        int size = list.size();
        List list2 = (List) dbe.l(j, fudVar);
        if (list2.isEmpty()) {
            if (list2 instanceof yxd) {
                list2 = new nxd(size);
            } else {
                list2 = new ArrayList(size);
            }
            dbe.d(j, fudVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof nae) {
                nae naeVar = (nae) list2;
                List nxdVar = new nxd(naeVar.a.size() + size);
                nxdVar.addAll(naeVar);
                arrayList = nxdVar;
            }
            dbe.d(j, fudVar, arrayList);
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
        dbe.d(j, fudVar, list);
    }
}
