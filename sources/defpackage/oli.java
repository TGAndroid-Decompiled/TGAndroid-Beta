package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class oli extends sli {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        kli kliVar;
        List list = (List) ani.g(obj2, j);
        int size = list.size();
        List list2 = (List) ani.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof mli) {
                list2 = new kli(size);
            } else if ((list2 instanceof jmi) && (list2 instanceof xki)) {
                list2 = ((xki) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            ani.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                ani.i(obj, j, arrayList);
                kliVar = arrayList;
            } else if (list2 instanceof ymi) {
                ymi ymiVar = (ymi) list2;
                kli kliVar2 = new kli(ymiVar.size() + size);
                kliVar2.addAll(kliVar2.b.size(), ymiVar);
                ani.i(obj, j, kliVar2);
                kliVar = kliVar2;
            } else if ((list2 instanceof jmi) && (list2 instanceof xki)) {
                xki xkiVar = (xki) list2;
                if (!((fji) xkiVar).a) {
                    list2 = xkiVar.zzg(list2.size() + size);
                    ani.i(obj, j, list2);
                }
            }
            list2 = kliVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        ani.i(obj, j, list);
    }
}
