package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class laf extends baf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(p6f p6fVar, p6f p6fVar2, long j) {
        ArrayList arrayList;
        List list = (List) ljf.l(p6fVar2, j);
        int size = list.size();
        List list2 = (List) ljf.l(p6fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof gaf) {
                list2 = new r9f(size);
            } else if ((list2 instanceof aff) && (list2 instanceof m8f)) {
                list2 = ((m8f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            ljf.d(j, p6fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ljf.d(j, p6fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof wif) {
                wif wifVar = (wif) list2;
                List r9fVar = new r9f(wifVar.a.size() + size);
                r9fVar.addAll(wifVar);
                ljf.d(j, p6fVar, r9fVar);
                arrayList = r9fVar;
            } else if ((list2 instanceof aff) && (list2 instanceof m8f)) {
                m8f m8fVar = (m8f) list2;
                if (!m8fVar.zza()) {
                    list2 = m8fVar.zza(list2.size() + size);
                    ljf.d(j, p6fVar, list2);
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
        ljf.d(j, p6fVar, list);
    }
}
