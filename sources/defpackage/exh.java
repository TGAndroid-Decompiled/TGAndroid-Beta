package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class exh extends uwh {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(ith ithVar, ith ithVar2, long j) {
        ArrayList arrayList;
        List list = (List) d6i.l(ithVar2, j);
        int size = list.size();
        List list2 = (List) d6i.l(ithVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zwh) {
                list2 = new kwh(size);
            } else if ((list2 instanceof s1i) && (list2 instanceof fvh)) {
                list2 = ((fvh) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            d6i.d(j, ithVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                d6i.d(j, ithVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof o5i) {
                o5i o5iVar = (o5i) list2;
                List kwhVar = new kwh(o5iVar.a.size() + size);
                kwhVar.addAll(o5iVar);
                d6i.d(j, ithVar, kwhVar);
                arrayList = kwhVar;
            } else if ((list2 instanceof s1i) && (list2 instanceof fvh)) {
                fvh fvhVar = (fvh) list2;
                if (!fvhVar.zza()) {
                    list2 = fvhVar.zza(list2.size() + size);
                    d6i.d(j, ithVar, list2);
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
        d6i.d(j, ithVar, list);
    }
}
