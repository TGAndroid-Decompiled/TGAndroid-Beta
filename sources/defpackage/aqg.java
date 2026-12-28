package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class aqg extends yog {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(blg blgVar, blg blgVar2, long j) {
        ArrayList arrayList;
        List list = (List) y1h.l(j, blgVar2);
        int size = list.size();
        List list2 = (List) y1h.l(j, blgVar);
        if (list2.isEmpty()) {
            if (list2 instanceof uog) {
                list2 = new kog(size);
            } else {
                list2 = new ArrayList(size);
            }
            y1h.d(j, blgVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof i1h) {
                i1h i1hVar = (i1h) list2;
                List kogVar = new kog(i1hVar.a.size() + size);
                kogVar.addAll(i1hVar);
                arrayList = kogVar;
            }
            y1h.d(j, blgVar, arrayList);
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
        y1h.d(j, blgVar, list);
    }
}
