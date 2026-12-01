package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class s1f extends i1f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(wxe wxeVar, wxe wxeVar2, long j) {
        ArrayList arrayList;
        List list = (List) raf.l(wxeVar2, j);
        int size = list.size();
        List list2 = (List) raf.l(wxeVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof n1f) {
                list2 = new y0f(size);
            } else if ((list2 instanceof g6f) && (list2 instanceof tze)) {
                list2 = ((tze) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            raf.d(j, wxeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                raf.d(j, wxeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof caf) {
                caf cafVar = (caf) list2;
                List y0fVar = new y0f(cafVar.a.size() + size);
                y0fVar.addAll(cafVar);
                raf.d(j, wxeVar, y0fVar);
                arrayList = y0fVar;
            } else if ((list2 instanceof g6f) && (list2 instanceof tze)) {
                tze tzeVar = (tze) list2;
                if (!tzeVar.zza()) {
                    list2 = tzeVar.zza(list2.size() + size);
                    raf.d(j, wxeVar, list2);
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
        raf.d(j, wxeVar, list);
    }
}
