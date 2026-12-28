package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class uhi extends yhi {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        qhi qhiVar;
        List list = (List) gji.g(obj2, j);
        int size = list.size();
        List list2 = (List) gji.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof shi) {
                list2 = new qhi(size);
            } else if ((list2 instanceof pii) && (list2 instanceof dhi)) {
                list2 = ((dhi) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            gji.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                gji.i(obj, j, arrayList);
                qhiVar = arrayList;
            } else if (list2 instanceof eji) {
                eji ejiVar = (eji) list2;
                qhi qhiVar2 = new qhi(ejiVar.size() + size);
                qhiVar2.addAll(qhiVar2.b.size(), ejiVar);
                gji.i(obj, j, qhiVar2);
                qhiVar = qhiVar2;
            } else if ((list2 instanceof pii) && (list2 instanceof dhi)) {
                dhi dhiVar = (dhi) list2;
                if (!((lfi) dhiVar).a) {
                    list2 = dhiVar.zzg(list2.size() + size);
                    gji.i(obj, j, list2);
                }
            }
            list2 = qhiVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        gji.i(obj, j, list);
    }
}
