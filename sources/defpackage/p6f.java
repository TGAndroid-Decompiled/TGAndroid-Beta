package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class p6f extends f6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(t2f t2fVar, t2f t2fVar2, long j) {
        ArrayList arrayList;
        List list = (List) pff.l(t2fVar2, j);
        int size = list.size();
        List list2 = (List) pff.l(t2fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof k6f) {
                list2 = new v5f(size);
            } else if ((list2 instanceof ebf) && (list2 instanceof q4f)) {
                list2 = ((q4f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            pff.d(j, t2fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                pff.d(j, t2fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof aff) {
                aff affVar = (aff) list2;
                List v5fVar = new v5f(affVar.a.size() + size);
                v5fVar.addAll(affVar);
                pff.d(j, t2fVar, v5fVar);
                arrayList = v5fVar;
            } else if ((list2 instanceof ebf) && (list2 instanceof q4f)) {
                q4f q4fVar = (q4f) list2;
                if (!q4fVar.zza()) {
                    list2 = q4fVar.zza(list2.size() + size);
                    pff.d(j, t2fVar, list2);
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
        pff.d(j, t2fVar, list);
    }
}
