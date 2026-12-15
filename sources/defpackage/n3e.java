package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class n3e extends l2e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(nyd nydVar, nyd nydVar2, long j) {
        ArrayList arrayList;
        List list = (List) lfe.l(j, nydVar2);
        int size = list.size();
        List list2 = (List) lfe.l(j, nydVar);
        if (list2.isEmpty()) {
            if (list2 instanceof g2e) {
                list2 = new v1e(size);
            } else {
                list2 = new ArrayList(size);
            }
            lfe.d(j, nydVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof vee) {
                vee veeVar = (vee) list2;
                List v1eVar = new v1e(veeVar.a.size() + size);
                v1eVar.addAll(veeVar);
                arrayList = v1eVar;
            }
            lfe.d(j, nydVar, arrayList);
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
        lfe.d(j, nydVar, list);
    }
}
