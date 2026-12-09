package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class f5f extends v4f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(j1f j1fVar, j1f j1fVar2, long j) {
        ArrayList arrayList;
        List list = (List) fef.l(j1fVar2, j);
        int size = list.size();
        List list2 = (List) fef.l(j1fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof a5f) {
                list2 = new l4f(size);
            } else if ((list2 instanceof u9f) && (list2 instanceof g3f)) {
                list2 = ((g3f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            fef.d(j, j1fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                fef.d(j, j1fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof qdf) {
                qdf qdfVar = (qdf) list2;
                List l4fVar = new l4f(qdfVar.a.size() + size);
                l4fVar.addAll(qdfVar);
                fef.d(j, j1fVar, l4fVar);
                arrayList = l4fVar;
            } else if ((list2 instanceof u9f) && (list2 instanceof g3f)) {
                g3f g3fVar = (g3f) list2;
                if (!g3fVar.zza()) {
                    list2 = g3fVar.zza(list2.size() + size);
                    fef.d(j, j1fVar, list2);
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
        fef.d(j, j1fVar, list);
    }
}
