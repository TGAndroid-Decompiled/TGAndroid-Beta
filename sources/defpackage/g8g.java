package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class g8g extends k8g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        c8g c8gVar;
        List list = (List) s9g.g(obj2, j);
        int size = list.size();
        List list2 = (List) s9g.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof e8g) {
                list2 = new c8g(size);
            } else if ((list2 instanceof b9g) && (list2 instanceof p7g)) {
                list2 = ((p7g) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            s9g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                s9g.i(obj, j, arrayList);
                c8gVar = arrayList;
            } else if (list2 instanceof q9g) {
                q9g q9gVar = (q9g) list2;
                c8g c8gVar2 = new c8g(q9gVar.size() + size);
                c8gVar2.addAll(c8gVar2.b.size(), q9gVar);
                s9g.i(obj, j, c8gVar2);
                c8gVar = c8gVar2;
            } else if ((list2 instanceof b9g) && (list2 instanceof p7g)) {
                p7g p7gVar = (p7g) list2;
                if (!((x5g) p7gVar).a) {
                    list2 = p7gVar.zzg(list2.size() + size);
                    s9g.i(obj, j, list2);
                }
            }
            list2 = c8gVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        s9g.i(obj, j, list);
    }
}
