package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class khf extends ahf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(odf odfVar, odf odfVar2, long j) {
        ArrayList arrayList;
        List list = (List) jqf.l(odfVar2, j);
        int size = list.size();
        List list2 = (List) jqf.l(odfVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof fhf) {
                list2 = new qgf(size);
            } else if ((list2 instanceof ylf) && (list2 instanceof lff)) {
                list2 = ((lff) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            jqf.d(j, odfVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                jqf.d(j, odfVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof upf) {
                upf upfVar = (upf) list2;
                List qgfVar = new qgf(upfVar.a.size() + size);
                qgfVar.addAll(upfVar);
                jqf.d(j, odfVar, qgfVar);
                arrayList = qgfVar;
            } else if ((list2 instanceof ylf) && (list2 instanceof lff)) {
                lff lffVar = (lff) list2;
                if (!lffVar.zza()) {
                    list2 = lffVar.zza(list2.size() + size);
                    jqf.d(j, odfVar, list2);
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
        jqf.d(j, odfVar, list);
    }
}
