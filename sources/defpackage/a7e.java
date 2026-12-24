package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class a7e extends y5e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(b2e b2eVar, b2e b2eVar2, long j) {
        ArrayList arrayList;
        List list = (List) yie.l(j, b2eVar2);
        int size = list.size();
        List list2 = (List) yie.l(j, b2eVar);
        if (list2.isEmpty()) {
            if (list2 instanceof t5e) {
                list2 = new h5e(size);
            } else {
                list2 = new ArrayList(size);
            }
            yie.d(j, b2eVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof iie) {
                iie iieVar = (iie) list2;
                List h5eVar = new h5e(iieVar.a.size() + size);
                h5eVar.addAll(iieVar);
                arrayList = h5eVar;
            }
            yie.d(j, b2eVar, arrayList);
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
        yie.d(j, b2eVar, list);
    }
}
