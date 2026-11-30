package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jvd extends hud {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(jqd jqdVar, jqd jqdVar2, long j) {
        ArrayList arrayList;
        List list = (List) h7e.l(j, jqdVar2);
        int size = list.size();
        List list2 = (List) h7e.l(j, jqdVar);
        if (list2.isEmpty()) {
            if (list2 instanceof cud) {
                list2 = new qtd(size);
            } else {
                list2 = new ArrayList(size);
            }
            h7e.d(j, jqdVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof r6e) {
                r6e r6eVar = (r6e) list2;
                List qtdVar = new qtd(r6eVar.a.size() + size);
                qtdVar.addAll(r6eVar);
                arrayList = qtdVar;
            }
            h7e.d(j, jqdVar, arrayList);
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
        h7e.d(j, jqdVar, list);
    }
}
