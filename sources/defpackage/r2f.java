package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class r2f extends h2f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(vye vyeVar, vye vyeVar2, long j) {
        ArrayList arrayList;
        List list = (List) sbf.l(vyeVar2, j);
        int size = list.size();
        List list2 = (List) sbf.l(vyeVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof m2f) {
                list2 = new x1f(size);
            } else if ((list2 instanceof g7f) && (list2 instanceof s0f)) {
                list2 = ((s0f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            sbf.d(j, vyeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                sbf.d(j, vyeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof dbf) {
                dbf dbfVar = (dbf) list2;
                List x1fVar = new x1f(dbfVar.a.size() + size);
                x1fVar.addAll(dbfVar);
                sbf.d(j, vyeVar, x1fVar);
                arrayList = x1fVar;
            } else if ((list2 instanceof g7f) && (list2 instanceof s0f)) {
                s0f s0fVar = (s0f) list2;
                if (!s0fVar.zza()) {
                    list2 = s0fVar.zza(list2.size() + size);
                    sbf.d(j, vyeVar, list2);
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
        sbf.d(j, vyeVar, list);
    }
}
