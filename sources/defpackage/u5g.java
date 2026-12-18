package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class u5g extends y5g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        q5g q5gVar;
        List list = (List) g7g.g(obj2, j);
        int size = list.size();
        List list2 = (List) g7g.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof s5g) {
                list2 = new q5g(size);
            } else if ((list2 instanceof p6g) && (list2 instanceof d5g)) {
                list2 = ((d5g) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            g7g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                g7g.i(obj, j, arrayList);
                q5gVar = arrayList;
            } else if (list2 instanceof e7g) {
                e7g e7gVar = (e7g) list2;
                q5g q5gVar2 = new q5g(e7gVar.size() + size);
                q5gVar2.addAll(q5gVar2.b.size(), e7gVar);
                g7g.i(obj, j, q5gVar2);
                q5gVar = q5gVar2;
            } else if ((list2 instanceof p6g) && (list2 instanceof d5g)) {
                d5g d5gVar = (d5g) list2;
                if (!((l3g) d5gVar).a) {
                    list2 = d5gVar.zzg(list2.size() + size);
                    g7g.i(obj, j, list2);
                }
            }
            list2 = q5gVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        g7g.i(obj, j, list);
    }
}
