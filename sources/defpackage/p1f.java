package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class p1f extends f1f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(txe txeVar, txe txeVar2, long j) {
        ArrayList arrayList;
        List list = (List) oaf.l(txeVar2, j);
        int size = list.size();
        List list2 = (List) oaf.l(txeVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof k1f) {
                list2 = new v0f(size);
            } else if ((list2 instanceof d6f) && (list2 instanceof qze)) {
                list2 = ((qze) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            oaf.d(j, txeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                oaf.d(j, txeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof z9f) {
                z9f z9fVar = (z9f) list2;
                List v0fVar = new v0f(z9fVar.a.size() + size);
                v0fVar.addAll(z9fVar);
                oaf.d(j, txeVar, v0fVar);
                arrayList = v0fVar;
            } else if ((list2 instanceof d6f) && (list2 instanceof qze)) {
                qze qzeVar = (qze) list2;
                if (!qzeVar.zza()) {
                    list2 = qzeVar.zza(list2.size() + size);
                    oaf.d(j, txeVar, list2);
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
        oaf.d(j, txeVar, list);
    }
}
