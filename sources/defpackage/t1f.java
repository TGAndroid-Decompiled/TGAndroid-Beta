package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class t1f extends j1f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void a(xxe xxeVar, xxe xxeVar2, long j) {
        ArrayList arrayList;
        List list = (List) saf.l(xxeVar2, j);
        int size = list.size();
        List list2 = (List) saf.l(xxeVar, j);
        if (list2.isEmpty()) {
            if (list2 instanceof o1f) {
                list2 = new z0f(size);
            } else if ((list2 instanceof h6f) && (list2 instanceof uze)) {
                list2 = ((uze) list2).zza(size);
            } else {
                list2 = new ArrayList(size);
            }
            saf.d(j, xxeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                saf.d(j, xxeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof daf) {
                daf dafVar = (daf) list2;
                List z0fVar = new z0f(dafVar.a.size() + size);
                z0fVar.addAll(dafVar);
                saf.d(j, xxeVar, z0fVar);
                arrayList = z0fVar;
            } else if ((list2 instanceof h6f) && (list2 instanceof uze)) {
                uze uzeVar = (uze) list2;
                if (!uzeVar.zza()) {
                    list2 = uzeVar.zza(list2.size() + size);
                    saf.d(j, xxeVar, list2);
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
        saf.d(j, xxeVar, list);
    }
}
