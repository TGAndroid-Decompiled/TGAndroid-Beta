package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class l4f extends b4f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(p0f p0fVar, p0f p0fVar2, long j) {
        ArrayList arrayList;
        List list = (List) mdf.l(p0fVar2, j);
        int size = list.size();
        List list2 = (List) mdf.l(p0fVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof g4f) {
                list2 = new r3f(size);
            } else if ((list2 instanceof a9f) && (list2 instanceof m2f)) {
                list2 = ((m2f) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            mdf.d(j, p0fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                mdf.d(j, p0fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof xcf) {
                xcf xcfVar = (xcf) list2;
                List r3fVar = new r3f(xcfVar.a.size() + size);
                r3fVar.addAll(xcfVar);
                mdf.d(j, p0fVar, r3fVar);
                arrayList = r3fVar;
            } else if ((list2 instanceof a9f) && (list2 instanceof m2f)) {
                m2f m2fVar = (m2f) list2;
                if (!m2fVar.zza()) {
                    list2 = m2fVar.zza(list2.size() + size);
                    mdf.d(j, p0fVar, list2);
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
        mdf.d(j, p0fVar, list);
    }
}
