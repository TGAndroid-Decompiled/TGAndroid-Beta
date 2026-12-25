package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class efe extends cee {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(eae eaeVar, eae eaeVar2, long j) {
        ArrayList arrayList;
        List list = (List) bre.l(j, eaeVar2);
        int size = list.size();
        List list2 = (List) bre.l(j, eaeVar);
        if (list2.isEmpty()) {
            if (list2 instanceof xde) {
                list2 = new mde(size);
            } else {
                list2 = new ArrayList(size);
            }
            bre.d(j, eaeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof lqe) {
                lqe lqeVar = (lqe) list2;
                List mdeVar = new mde(lqeVar.a.size() + size);
                mdeVar.addAll(lqeVar);
                arrayList = mdeVar;
            }
            bre.d(j, eaeVar, arrayList);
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
        bre.d(j, eaeVar, list);
    }
}
