package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class cyd extends zwd {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(ctd ctdVar, ctd ctdVar2, long j) {
        ArrayList arrayList;
        List list = (List) aae.l(j, ctdVar2);
        int size = list.size();
        List list2 = (List) aae.l(j, ctdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof uwd) {
                list2 = new jwd(size);
            } else {
                list2 = new ArrayList(size);
            }
            aae.d(j, ctdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof k9e) {
                k9e k9eVar = (k9e) list2;
                List jwdVar = new jwd(k9eVar.a.size() + size);
                jwdVar.addAll(k9eVar);
                arrayList = jwdVar;
            }
            aae.d(j, ctdVar, arrayList);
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
        aae.d(j, ctdVar, list);
    }
}
