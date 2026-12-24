package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class maf extends caf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(q6f q6fVar, q6f q6fVar2, long j) {
        ArrayList arrayList;
        List list = (List) mjf.l(q6fVar2, j);
        int size = list.size();
        List list2 = (List) mjf.l(q6fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof haf) {
                list2 = new s9f(size);
            } else if ((list2 instanceof bff) && (list2 instanceof n8f)) {
                list2 = ((n8f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            mjf.d(j, q6fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                mjf.d(j, q6fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof xif) {
                xif xifVar = (xif) list2;
                List s9fVar = new s9f(xifVar.a.size() + size);
                s9fVar.addAll(xifVar);
                mjf.d(j, q6fVar, s9fVar);
                arrayList = s9fVar;
            } else if ((list2 instanceof bff) && (list2 instanceof n8f)) {
                n8f n8fVar = (n8f) list2;
                if (!n8fVar.zza()) {
                    list2 = n8fVar.zza(list2.size() + size);
                    mjf.d(j, q6fVar, list2);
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
        mjf.d(j, q6fVar, list);
    }
}
