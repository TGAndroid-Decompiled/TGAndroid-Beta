package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class s1e extends p0e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(swd swdVar, swd swdVar2, long j) {
        ArrayList arrayList;
        List list = (List) qde.l(j, swdVar2);
        int size = list.size();
        List list2 = (List) qde.l(j, swdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof k0e) {
                list2 = new zzd(size);
            } else {
                list2 = new ArrayList(size);
            }
            qde.d(j, swdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof ade) {
                ade adeVar = (ade) list2;
                List zzdVar = new zzd(adeVar.a.size() + size);
                zzdVar.addAll(adeVar);
                arrayList = zzdVar;
            }
            qde.d(j, swdVar, arrayList);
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
        qde.d(j, swdVar, list);
    }
}
