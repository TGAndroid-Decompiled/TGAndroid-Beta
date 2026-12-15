package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class kvf extends ovf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        gvf gvfVar;
        List list = (List) wwf.g(obj2, j);
        int size = list.size();
        List list2 = (List) wwf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof ivf) {
                list2 = new gvf(size);
            } else if ((list2 instanceof fwf) && (list2 instanceof tuf)) {
                list2 = ((tuf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            wwf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                wwf.i(obj, j, arrayList);
                gvfVar = arrayList;
            } else if (list2 instanceof uwf) {
                uwf uwfVar = (uwf) list2;
                gvf gvfVar2 = new gvf(uwfVar.size() + size);
                gvfVar2.addAll(gvfVar2.b.size(), uwfVar);
                wwf.i(obj, j, gvfVar2);
                gvfVar = gvfVar2;
            } else if ((list2 instanceof fwf) && (list2 instanceof tuf)) {
                tuf tufVar = (tuf) list2;
                if (!((btf) tufVar).a) {
                    list2 = tufVar.zzg(list2.size() + size);
                    wwf.i(obj, j, list2);
                }
            }
            list2 = gvfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        wwf.i(obj, j, list);
    }
}
