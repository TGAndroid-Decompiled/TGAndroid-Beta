package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class hnf extends lnf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        dnf dnfVar;
        List list = (List) tof.g(obj2, j);
        int size = list.size();
        List list2 = (List) tof.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof fnf) {
                list2 = new dnf(size);
            } else if ((list2 instanceof cof) && (list2 instanceof qmf)) {
                list2 = ((qmf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            tof.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                tof.i(obj, j, arrayList);
                dnfVar = arrayList;
            } else if (list2 instanceof rof) {
                rof rofVar = (rof) list2;
                dnf dnfVar2 = new dnf(rofVar.size() + size);
                dnfVar2.addAll(dnfVar2.b.size(), rofVar);
                tof.i(obj, j, dnfVar2);
                dnfVar = dnfVar2;
            } else if ((list2 instanceof cof) && (list2 instanceof qmf)) {
                qmf qmfVar = (qmf) list2;
                if (!((ykf) qmfVar).a) {
                    list2 = qmfVar.zzg(list2.size() + size);
                    tof.i(obj, j, list2);
                }
            }
            list2 = dnfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        tof.i(obj, j, list);
    }
}
