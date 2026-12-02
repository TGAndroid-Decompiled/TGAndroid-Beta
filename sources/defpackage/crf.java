package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class crf extends grf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        yqf yqfVar;
        List list = (List) osf.g(obj2, j);
        int size = list.size();
        List list2 = (List) osf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof arf) {
                list2 = new yqf(size);
            } else if ((list2 instanceof xrf) && (list2 instanceof lqf)) {
                list2 = ((lqf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            osf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                osf.i(obj, j, arrayList);
                yqfVar = arrayList;
            } else if (list2 instanceof msf) {
                msf msfVar = (msf) list2;
                yqf yqfVar2 = new yqf(msfVar.size() + size);
                yqfVar2.addAll(yqfVar2.b.size(), msfVar);
                osf.i(obj, j, yqfVar2);
                yqfVar = yqfVar2;
            } else if ((list2 instanceof xrf) && (list2 instanceof lqf)) {
                lqf lqfVar = (lqf) list2;
                if (!((tof) lqfVar).a) {
                    list2 = lqfVar.zzg(list2.size() + size);
                    osf.i(obj, j, list2);
                }
            }
            list2 = yqfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        osf.i(obj, j, list);
    }
}
