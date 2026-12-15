package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class r3e extends p2e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(ryd rydVar, ryd rydVar2, long j) {
        ArrayList arrayList;
        List list = (List) pfe.l(j, rydVar2);
        int size = list.size();
        List list2 = (List) pfe.l(j, rydVar);
        if (list2.isEmpty()) {
            if (list2 instanceof k2e) {
                list2 = new z1e(size);
            } else {
                list2 = new ArrayList(size);
            }
            pfe.d(j, rydVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof zee) {
                zee zeeVar = (zee) list2;
                List z1eVar = new z1e(zeeVar.a.size() + size);
                z1eVar.addAll(zeeVar);
                arrayList = z1eVar;
            }
            pfe.d(j, rydVar, arrayList);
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
        pfe.d(j, rydVar, list);
    }
}
