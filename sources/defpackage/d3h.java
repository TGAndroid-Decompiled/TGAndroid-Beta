package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class d3h extends t2h {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(hzg hzgVar, hzg hzgVar2, long j) {
        ArrayList arrayList;
        List list = (List) cch.l(hzgVar2, j);
        int size = list.size();
        List list2 = (List) cch.l(hzgVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof y2h) {
                list2 = new j2h(size);
            } else if ((list2 instanceof s7h) && (list2 instanceof e1h)) {
                list2 = ((e1h) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            cch.d(j, hzgVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                cch.d(j, hzgVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof nbh) {
                nbh nbhVar = (nbh) list2;
                List j2hVar = new j2h(nbhVar.a.size() + size);
                j2hVar.addAll(nbhVar);
                cch.d(j, hzgVar, j2hVar);
                arrayList = j2hVar;
            } else if ((list2 instanceof s7h) && (list2 instanceof e1h)) {
                e1h e1hVar = (e1h) list2;
                if (!e1hVar.zza()) {
                    list2 = e1hVar.zza(list2.size() + size);
                    cch.d(j, hzgVar, list2);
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
        cch.d(j, hzgVar, list);
    }
}
