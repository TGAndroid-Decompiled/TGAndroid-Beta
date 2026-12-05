package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class qsf extends usf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        msf msfVar;
        List list = (List) cuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) cuf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof osf) {
                list2 = new msf(size);
            } else if ((list2 instanceof ltf) && (list2 instanceof zrf)) {
                list2 = ((zrf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            cuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                cuf.i(obj, j, arrayList);
                msfVar = arrayList;
            } else if (list2 instanceof auf) {
                auf aufVar = (auf) list2;
                msf msfVar2 = new msf(aufVar.size() + size);
                msfVar2.addAll(msfVar2.b.size(), aufVar);
                cuf.i(obj, j, msfVar2);
                msfVar = msfVar2;
            } else if ((list2 instanceof ltf) && (list2 instanceof zrf)) {
                zrf zrfVar = (zrf) list2;
                if (!((hqf) zrfVar).a) {
                    list2 = zrfVar.zzg(list2.size() + size);
                    cuf.i(obj, j, list2);
                }
            }
            list2 = msfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        cuf.i(obj, j, list);
    }
}
