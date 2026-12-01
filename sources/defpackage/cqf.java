package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class cqf extends gqf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        ypf ypfVar;
        List list = (List) orf.g(obj2, j);
        int size = list.size();
        List list2 = (List) orf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof aqf) {
                list2 = new ypf(size);
            } else if ((list2 instanceof xqf) && (list2 instanceof lpf)) {
                list2 = ((lpf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            orf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                orf.i(obj, j, arrayList);
                ypfVar = arrayList;
            } else if (list2 instanceof mrf) {
                mrf mrfVar = (mrf) list2;
                ypf ypfVar2 = new ypf(mrfVar.size() + size);
                ypfVar2.addAll(ypfVar2.b.size(), mrfVar);
                orf.i(obj, j, ypfVar2);
                ypfVar = ypfVar2;
            } else if ((list2 instanceof xqf) && (list2 instanceof lpf)) {
                lpf lpfVar = (lpf) list2;
                if (!((tnf) lpfVar).a) {
                    list2 = lpfVar.zzg(list2.size() + size);
                    orf.i(obj, j, list2);
                }
            }
            list2 = ypfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        orf.i(obj, j, list);
    }
}
