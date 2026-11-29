package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class tnf extends xnf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        pnf pnfVar;
        List list = (List) fpf.g(obj2, j);
        int size = list.size();
        List list2 = (List) fpf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof rnf) {
                list2 = new pnf(size);
            } else if ((list2 instanceof oof) && (list2 instanceof cnf)) {
                list2 = ((cnf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            fpf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                fpf.i(obj, j, arrayList);
                pnfVar = arrayList;
            } else if (list2 instanceof dpf) {
                dpf dpfVar = (dpf) list2;
                pnf pnfVar2 = new pnf(dpfVar.size() + size);
                pnfVar2.addAll(pnfVar2.b.size(), dpfVar);
                fpf.i(obj, j, pnfVar2);
                pnfVar = pnfVar2;
            } else if ((list2 instanceof oof) && (list2 instanceof cnf)) {
                cnf cnfVar = (cnf) list2;
                if (!((klf) cnfVar).a) {
                    list2 = cnfVar.zzg(list2.size() + size);
                    fpf.i(obj, j, list2);
                }
            }
            list2 = pnfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        fpf.i(obj, j, list);
    }
}
