package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class tzf extends ryf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(uuf uufVar, uuf uufVar2, long j) {
        ArrayList arrayList;
        List list = (List) qbg.l(j, uufVar2);
        int size = list.size();
        List list2 = (List) qbg.l(j, uufVar);
        if (list2.isEmpty()) {
            if (list2 instanceof myf) {
                list2 = new byf(size);
            } else {
                list2 = new ArrayList(size);
            }
            qbg.d(j, uufVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof abg) {
                abg abgVar = (abg) list2;
                List byfVar = new byf(abgVar.a.size() + size);
                byfVar.addAll(abgVar);
                arrayList = byfVar;
            }
            qbg.d(j, uufVar, arrayList);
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
        qbg.d(j, uufVar, list);
    }
}
