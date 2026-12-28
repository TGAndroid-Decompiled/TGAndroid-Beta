package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class kth extends ath {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(oph ophVar, oph ophVar2, long j) {
        ArrayList arrayList;
        List list = (List) k2i.l(ophVar2, j);
        int size = list.size();
        List list2 = (List) k2i.l(ophVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof fth) {
                list2 = new qsh(size);
            } else if ((list2 instanceof ayh) && (list2 instanceof mrh)) {
                list2 = ((mrh) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            k2i.d(j, ophVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                k2i.d(j, ophVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof v1i) {
                v1i v1iVar = (v1i) list2;
                List qshVar = new qsh(v1iVar.a.size() + size);
                qshVar.addAll(v1iVar);
                k2i.d(j, ophVar, qshVar);
                arrayList = qshVar;
            } else if ((list2 instanceof ayh) && (list2 instanceof mrh)) {
                mrh mrhVar = (mrh) list2;
                if (!mrhVar.zza()) {
                    list2 = mrhVar.zza(list2.size() + size);
                    k2i.d(j, ophVar, list2);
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
        k2i.d(j, ophVar, list);
    }
}
