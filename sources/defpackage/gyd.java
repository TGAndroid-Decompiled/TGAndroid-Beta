package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class gyd extends dxd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(gtd gtdVar, gtd gtdVar2, long j) {
        ArrayList arrayList;
        List list = (List) eae.l(j, gtdVar2);
        int size = list.size();
        List list2 = (List) eae.l(j, gtdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof ywd) {
                list2 = new nwd(size);
            } else {
                list2 = new ArrayList(size);
            }
            eae.d(j, gtdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof o9e) {
                o9e o9eVar = (o9e) list2;
                List nwdVar = new nwd(o9eVar.a.size() + size);
                nwdVar.addAll(o9eVar);
                arrayList = nwdVar;
            }
            eae.d(j, gtdVar, arrayList);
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
        eae.d(j, gtdVar, list);
    }
}
