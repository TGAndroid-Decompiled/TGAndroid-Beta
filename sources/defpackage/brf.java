package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class brf extends frf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        xqf xqfVar;
        List list = (List) nsf.g(obj2, j);
        int size = list.size();
        List list2 = (List) nsf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zqf) {
                list2 = new xqf(size);
            } else if ((list2 instanceof wrf) && (list2 instanceof kqf)) {
                list2 = ((kqf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            nsf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                nsf.i(obj, j, arrayList);
                xqfVar = arrayList;
            } else if (list2 instanceof lsf) {
                lsf lsfVar = (lsf) list2;
                xqf xqfVar2 = new xqf(lsfVar.size() + size);
                xqfVar2.addAll(xqfVar2.b.size(), lsfVar);
                nsf.i(obj, j, xqfVar2);
                xqfVar = xqfVar2;
            } else if ((list2 instanceof wrf) && (list2 instanceof kqf)) {
                kqf kqfVar = (kqf) list2;
                if (!((sof) kqfVar).a) {
                    list2 = kqfVar.zzg(list2.size() + size);
                    nsf.i(obj, j, list2);
                }
            }
            list2 = xqfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        nsf.i(obj, j, list);
    }
}
