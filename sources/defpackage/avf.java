package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class avf extends evf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        wuf wufVar;
        List list = (List) mwf.g(obj2, j);
        int size = list.size();
        List list2 = (List) mwf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof yuf) {
                list2 = new wuf(size);
            } else if ((list2 instanceof vvf) && (list2 instanceof juf)) {
                list2 = ((juf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            mwf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                mwf.i(obj, j, arrayList);
                wufVar = arrayList;
            } else if (list2 instanceof kwf) {
                kwf kwfVar = (kwf) list2;
                wuf wufVar2 = new wuf(kwfVar.size() + size);
                wufVar2.addAll(wufVar2.b.size(), kwfVar);
                mwf.i(obj, j, wufVar2);
                wufVar = wufVar2;
            } else if ((list2 instanceof vvf) && (list2 instanceof juf)) {
                juf jufVar = (juf) list2;
                if (!((rsf) jufVar).a) {
                    list2 = jufVar.zzg(list2.size() + size);
                    mwf.i(obj, j, list2);
                }
            }
            list2 = wufVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        mwf.i(obj, j, list);
    }
}
