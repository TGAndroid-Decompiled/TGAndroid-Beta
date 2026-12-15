package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class d7f extends t6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(h3f h3fVar, h3f h3fVar2, long j) {
        ArrayList arrayList;
        List list = (List) dgf.l(h3fVar2, j);
        int size = list.size();
        List list2 = (List) dgf.l(h3fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof y6f) {
                list2 = new j6f(size);
            } else if ((list2 instanceof sbf) && (list2 instanceof e5f)) {
                list2 = ((e5f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            dgf.d(j, h3fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                dgf.d(j, h3fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof off) {
                off offVar = (off) list2;
                List j6fVar = new j6f(offVar.a.size() + size);
                j6fVar.addAll(offVar);
                dgf.d(j, h3fVar, j6fVar);
                arrayList = j6fVar;
            } else if ((list2 instanceof sbf) && (list2 instanceof e5f)) {
                e5f e5fVar = (e5f) list2;
                if (!e5fVar.zza()) {
                    list2 = e5fVar.zza(list2.size() + size);
                    dgf.d(j, h3fVar, list2);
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
        dgf.d(j, h3fVar, list);
    }
}
