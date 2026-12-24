package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class nge extends lfe {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(mbe mbeVar, mbe mbeVar2, long j) {
        ArrayList arrayList;
        List list = (List) kse.l(j, mbeVar2);
        int size = list.size();
        List list2 = (List) kse.l(j, mbeVar);
        if (list2.isEmpty()) {
            if (list2 instanceof gfe) {
                list2 = new vee(size);
            } else {
                list2 = new ArrayList(size);
            }
            kse.d(j, mbeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof ure) {
                ure ureVar = (ure) list2;
                List veeVar = new vee(ureVar.a.size() + size);
                veeVar.addAll(ureVar);
                arrayList = veeVar;
            }
            kse.d(j, mbeVar, arrayList);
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
        kse.d(j, mbeVar, list);
    }
}
