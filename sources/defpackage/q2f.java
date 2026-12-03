package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class q2f extends g2f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(uye uyeVar, uye uyeVar2, long j) {
        ArrayList arrayList;
        List list = (List) rbf.l(uyeVar2, j);
        int size = list.size();
        List list2 = (List) rbf.l(uyeVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof l2f) {
                list2 = new w1f(size);
            } else if ((list2 instanceof f7f) && (list2 instanceof r0f)) {
                list2 = ((r0f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            rbf.d(j, uyeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                rbf.d(j, uyeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof cbf) {
                cbf cbfVar = (cbf) list2;
                List w1fVar = new w1f(cbfVar.a.size() + size);
                w1fVar.addAll(cbfVar);
                rbf.d(j, uyeVar, w1fVar);
                arrayList = w1fVar;
            } else if ((list2 instanceof f7f) && (list2 instanceof r0f)) {
                r0f r0fVar = (r0f) list2;
                if (!r0fVar.zza()) {
                    list2 = r0fVar.zza(list2.size() + size);
                    rbf.d(j, uyeVar, list2);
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
        rbf.d(j, uyeVar, list);
    }
}
