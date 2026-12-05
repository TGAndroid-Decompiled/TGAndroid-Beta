package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class h4f extends x3f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(l0f l0fVar, l0f l0fVar2, long j) {
        ArrayList arrayList;
        List list = (List) gdf.l(l0fVar2, j);
        int size = list.size();
        List list2 = (List) gdf.l(l0fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof c4f) {
                list2 = new n3f(size);
            } else if ((list2 instanceof v8f) && (list2 instanceof i2f)) {
                list2 = ((i2f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            gdf.d(j, l0fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                gdf.d(j, l0fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof rcf) {
                rcf rcfVar = (rcf) list2;
                List n3fVar = new n3f(rcfVar.a.size() + size);
                n3fVar.addAll(rcfVar);
                gdf.d(j, l0fVar, n3fVar);
                arrayList = n3fVar;
            } else if ((list2 instanceof v8f) && (list2 instanceof i2f)) {
                i2f i2fVar = (i2f) list2;
                if (!i2fVar.zza()) {
                    list2 = i2fVar.zza(list2.size() + size);
                    gdf.d(j, l0fVar, list2);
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
        gdf.d(j, l0fVar, list);
    }
}
