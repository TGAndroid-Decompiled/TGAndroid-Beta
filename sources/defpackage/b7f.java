package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class b7f extends r6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(f3f f3fVar, f3f f3fVar2, long j) {
        ArrayList arrayList;
        List list = (List) bgf.l(f3fVar2, j);
        int size = list.size();
        List list2 = (List) bgf.l(f3fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof w6f) {
                list2 = new h6f(size);
            } else if ((list2 instanceof qbf) && (list2 instanceof c5f)) {
                list2 = ((c5f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            bgf.d(j, f3fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                bgf.d(j, f3fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof mff) {
                mff mffVar = (mff) list2;
                List h6fVar = new h6f(mffVar.a.size() + size);
                h6fVar.addAll(mffVar);
                bgf.d(j, f3fVar, h6fVar);
                arrayList = h6fVar;
            } else if ((list2 instanceof qbf) && (list2 instanceof c5f)) {
                c5f c5fVar = (c5f) list2;
                if (!c5fVar.zza()) {
                    list2 = c5fVar.zza(list2.size() + size);
                    bgf.d(j, f3fVar, list2);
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
        bgf.d(j, f3fVar, list);
    }
}
