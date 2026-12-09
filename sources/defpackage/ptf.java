package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ptf extends ttf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        ltf ltfVar;
        List list = (List) bvf.g(obj2, j);
        int size = list.size();
        List list2 = (List) bvf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof ntf) {
                list2 = new ltf(size);
            } else if ((list2 instanceof kuf) && (list2 instanceof ysf)) {
                list2 = ((ysf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            bvf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                bvf.i(obj, j, arrayList);
                ltfVar = arrayList;
            } else if (list2 instanceof zuf) {
                zuf zufVar = (zuf) list2;
                ltf ltfVar2 = new ltf(zufVar.size() + size);
                ltfVar2.addAll(ltfVar2.b.size(), zufVar);
                bvf.i(obj, j, ltfVar2);
                ltfVar = ltfVar2;
            } else if ((list2 instanceof kuf) && (list2 instanceof ysf)) {
                ysf ysfVar = (ysf) list2;
                if (!((grf) ysfVar).a) {
                    list2 = ysfVar.zzg(list2.size() + size);
                    bvf.i(obj, j, list2);
                }
            }
            list2 = ltfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        bvf.i(obj, j, list);
    }
}
