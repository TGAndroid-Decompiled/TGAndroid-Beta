package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class bqf extends fqf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        xpf xpfVar;
        List list = (List) nrf.g(obj2, j);
        int size = list.size();
        List list2 = (List) nrf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zpf) {
                list2 = new xpf(size);
            } else if ((list2 instanceof wqf) && (list2 instanceof kpf)) {
                list2 = ((kpf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            nrf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                nrf.i(obj, j, arrayList);
                xpfVar = arrayList;
            } else if (list2 instanceof lrf) {
                lrf lrfVar = (lrf) list2;
                xpf xpfVar2 = new xpf(lrfVar.size() + size);
                xpfVar2.addAll(xpfVar2.b.size(), lrfVar);
                nrf.i(obj, j, xpfVar2);
                xpfVar = xpfVar2;
            } else if ((list2 instanceof wqf) && (list2 instanceof kpf)) {
                kpf kpfVar = (kpf) list2;
                if (!((snf) kpfVar).a) {
                    list2 = kpfVar.zzg(list2.size() + size);
                    nrf.i(obj, j, list2);
                }
            }
            list2 = xpfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        nrf.i(obj, j, list);
    }
}
