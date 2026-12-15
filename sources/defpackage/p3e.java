package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class p3e extends n2e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(pyd pydVar, pyd pydVar2, long j) {
        ArrayList arrayList;
        List list = (List) nfe.l(j, pydVar2);
        int size = list.size();
        List list2 = (List) nfe.l(j, pydVar);
        if (list2.isEmpty()) {
            if (list2 instanceof i2e) {
                list2 = new x1e(size);
            } else {
                list2 = new ArrayList(size);
            }
            nfe.d(j, pydVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof xee) {
                xee xeeVar = (xee) list2;
                List x1eVar = new x1e(xeeVar.a.size() + size);
                x1eVar.addAll(xeeVar);
                arrayList = x1eVar;
            }
            nfe.d(j, pydVar, arrayList);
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
        nfe.d(j, pydVar, list);
    }
}
