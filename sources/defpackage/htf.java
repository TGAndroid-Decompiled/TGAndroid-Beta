package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class htf extends ltf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        dtf dtfVar;
        List list = (List) tuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) tuf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof ftf) {
                list2 = new dtf(size);
            } else if ((list2 instanceof cuf) && (list2 instanceof qsf)) {
                list2 = ((qsf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            tuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                tuf.i(obj, j, arrayList);
                dtfVar = arrayList;
            } else if (list2 instanceof ruf) {
                ruf rufVar = (ruf) list2;
                dtf dtfVar2 = new dtf(rufVar.size() + size);
                dtfVar2.addAll(dtfVar2.b.size(), rufVar);
                tuf.i(obj, j, dtfVar2);
                dtfVar = dtfVar2;
            } else if ((list2 instanceof cuf) && (list2 instanceof qsf)) {
                qsf qsfVar = (qsf) list2;
                if (!((yqf) qsfVar).a) {
                    list2 = qsfVar.zzg(list2.size() + size);
                    tuf.i(obj, j, list2);
                }
            }
            list2 = dtfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        tuf.i(obj, j, list);
    }
}
