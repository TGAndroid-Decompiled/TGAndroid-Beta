package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class mvf extends qvf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        ivf ivfVar;
        List list = (List) ywf.g(obj2, j);
        int size = list.size();
        List list2 = (List) ywf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof kvf) {
                list2 = new ivf(size);
            } else if ((list2 instanceof hwf) && (list2 instanceof vuf)) {
                list2 = ((vuf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            ywf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                ywf.i(obj, j, arrayList);
                ivfVar = arrayList;
            } else if (list2 instanceof wwf) {
                wwf wwfVar = (wwf) list2;
                ivf ivfVar2 = new ivf(wwfVar.size() + size);
                ivfVar2.addAll(ivfVar2.b.size(), wwfVar);
                ywf.i(obj, j, ivfVar2);
                ivfVar = ivfVar2;
            } else if ((list2 instanceof hwf) && (list2 instanceof vuf)) {
                vuf vufVar = (vuf) list2;
                if (!((dtf) vufVar).a) {
                    list2 = vufVar.zzg(list2.size() + size);
                    ywf.i(obj, j, list2);
                }
            }
            list2 = ivfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        ywf.i(obj, j, list);
    }
}
