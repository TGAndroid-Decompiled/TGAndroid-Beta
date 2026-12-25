package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class oif extends eif {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(sef sefVar, sef sefVar2, long j) {
        ArrayList arrayList;
        List list = (List) nrf.l(sefVar2, j);
        int size = list.size();
        List list2 = (List) nrf.l(sefVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof jif) {
                list2 = new uhf(size);
            } else if ((list2 instanceof dnf) && (list2 instanceof pgf)) {
                list2 = ((pgf) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            nrf.d(j, sefVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                nrf.d(j, sefVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof yqf) {
                yqf yqfVar = (yqf) list2;
                List uhfVar = new uhf(yqfVar.a.size() + size);
                uhfVar.addAll(yqfVar);
                nrf.d(j, sefVar, uhfVar);
                arrayList = uhfVar;
            } else if ((list2 instanceof dnf) && (list2 instanceof pgf)) {
                pgf pgfVar = (pgf) list2;
                if (!pgfVar.zza()) {
                    list2 = pgfVar.zza(list2.size() + size);
                    nrf.d(j, sefVar, list2);
                }
            }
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
        nrf.d(j, sefVar, list);
    }
}
