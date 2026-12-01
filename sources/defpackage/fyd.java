package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class fyd extends cxd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(ftd ftdVar, ftd ftdVar2, long j) {
        ArrayList arrayList;
        List list = (List) dae.l(j, ftdVar2);
        int size = list.size();
        List list2 = (List) dae.l(j, ftdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof xwd) {
                list2 = new mwd(size);
            } else {
                list2 = new ArrayList(size);
            }
            dae.d(j, ftdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof n9e) {
                n9e n9eVar = (n9e) list2;
                List mwdVar = new mwd(n9eVar.a.size() + size);
                mwdVar.addAll(n9eVar);
                arrayList = mwdVar;
            }
            dae.d(j, ftdVar, arrayList);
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
        dae.d(j, ftdVar, list);
    }
}
