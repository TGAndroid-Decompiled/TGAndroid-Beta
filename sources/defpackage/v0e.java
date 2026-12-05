package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class v0e extends szd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(uvd uvdVar, uvd uvdVar2, long j) {
        ArrayList arrayList;
        List list = (List) sce.l(j, uvdVar2);
        int size = list.size();
        List list2 = (List) sce.l(j, uvdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof nzd) {
                list2 = new czd(size);
            } else {
                list2 = new ArrayList(size);
            }
            sce.d(j, uvdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof cce) {
                cce cceVar = (cce) list2;
                List czdVar = new czd(cceVar.a.size() + size);
                czdVar.addAll(cceVar);
                arrayList = czdVar;
            }
            sce.d(j, uvdVar, arrayList);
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
        sce.d(j, uvdVar, list);
    }
}
