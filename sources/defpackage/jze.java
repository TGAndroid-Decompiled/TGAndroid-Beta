package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jze extends zye {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(nve nveVar, nve nveVar2, long j) {
        ArrayList arrayList;
        List list = (List) j8f.l(nveVar2, j);
        int size = list.size();
        List list2 = (List) j8f.l(nveVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof eze) {
                list2 = new pye(size);
            } else if ((list2 instanceof y3f) && (list2 instanceof kxe)) {
                list2 = ((kxe) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            j8f.d(j, nveVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                j8f.d(j, nveVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof u7f) {
                u7f u7fVar = (u7f) list2;
                List pyeVar = new pye(u7fVar.a.size() + size);
                pyeVar.addAll(u7fVar);
                j8f.d(j, nveVar, pyeVar);
                arrayList = pyeVar;
            } else if ((list2 instanceof y3f) && (list2 instanceof kxe)) {
                kxe kxeVar = (kxe) list2;
                if (!kxeVar.zza()) {
                    list2 = kxeVar.zza(list2.size() + size);
                    j8f.d(j, nveVar, list2);
                }
            }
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
        j8f.d(j, nveVar, list);
    }
}
