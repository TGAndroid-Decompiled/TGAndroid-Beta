package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class nrh extends rrh {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        jrh jrhVar;
        List list = (List) zsh.g(obj2, j);
        int size = list.size();
        List list2 = (List) zsh.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof lrh) {
                list2 = new jrh(size);
            } else if ((list2 instanceof ish) && (list2 instanceof wqh)) {
                list2 = ((wqh) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            zsh.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                zsh.i(obj, j, arrayList);
                jrhVar = arrayList;
            } else if (list2 instanceof xsh) {
                xsh xshVar = (xsh) list2;
                jrh jrhVar2 = new jrh(xshVar.size() + size);
                jrhVar2.addAll(jrhVar2.b.size(), xshVar);
                zsh.i(obj, j, jrhVar2);
                jrhVar = jrhVar2;
            } else if ((list2 instanceof ish) && (list2 instanceof wqh)) {
                wqh wqhVar = (wqh) list2;
                if (!((dph) wqhVar).a) {
                    list2 = wqhVar.zzg(list2.size() + size);
                    zsh.i(obj, j, list2);
                }
            }
            list2 = jrhVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zsh.i(obj, j, list);
    }
}
