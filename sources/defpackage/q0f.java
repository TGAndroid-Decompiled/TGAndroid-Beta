package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class q0f extends g0f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(uwe uweVar, uwe uweVar2, long j) {
        ArrayList arrayList;
        List list = (List) p9f.l(uweVar2, j);
        int size = list.size();
        List list2 = (List) p9f.l(uweVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof l0f) {
                list2 = new wze(size);
            } else if ((list2 instanceof e5f) && (list2 instanceof rye)) {
                list2 = ((rye) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            p9f.d(j, uweVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                p9f.d(j, uweVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof a9f) {
                a9f a9fVar = (a9f) list2;
                List wzeVar = new wze(a9fVar.a.size() + size);
                wzeVar.addAll(a9fVar);
                p9f.d(j, uweVar, wzeVar);
                arrayList = wzeVar;
            } else if ((list2 instanceof e5f) && (list2 instanceof rye)) {
                rye ryeVar = (rye) list2;
                if (!ryeVar.zza()) {
                    list2 = ryeVar.zza(list2.size() + size);
                    p9f.d(j, uweVar, list2);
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
        p9f.d(j, uweVar, list);
    }
}
