package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class fzd extends cyd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(eud eudVar, eud eudVar2, long j) {
        ArrayList arrayList;
        List list = (List) cbe.l(j, eudVar2);
        int size = list.size();
        List list2 = (List) cbe.l(j, eudVar);
        if (list2.isEmpty()) {
            if (list2 instanceof xxd) {
                list2 = new mxd(size);
            } else {
                list2 = new ArrayList(size);
            }
            cbe.d(j, eudVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof mae) {
                mae maeVar = (mae) list2;
                List mxdVar = new mxd(maeVar.a.size() + size);
                mxdVar.addAll(maeVar);
                arrayList = mxdVar;
            }
            cbe.d(j, eudVar, arrayList);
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
        cbe.d(j, eudVar, list);
    }
}
