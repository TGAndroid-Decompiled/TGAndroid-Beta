package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ovf extends svf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override
    public final void b(long j, Object obj, Object obj2) {
        kvf kvfVar;
        List list = (List) axf.g(obj2, j);
        int size = list.size();
        List list2 = (List) axf.g(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof mvf) {
                list2 = new kvf(size);
            } else if ((list2 instanceof jwf) && (list2 instanceof xuf)) {
                list2 = ((xuf) list2).zzg(size);
            } else {
                list2 = new ArrayList(size);
            }
            axf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                axf.i(obj, j, arrayList);
                kvfVar = arrayList;
            } else if (list2 instanceof ywf) {
                ywf ywfVar = (ywf) list2;
                kvf kvfVar2 = new kvf(ywfVar.size() + size);
                kvfVar2.addAll(kvfVar2.b.size(), ywfVar);
                axf.i(obj, j, kvfVar2);
                kvfVar = kvfVar2;
            } else if ((list2 instanceof jwf) && (list2 instanceof xuf)) {
                xuf xufVar = (xuf) list2;
                if (!((ftf) xufVar).a) {
                    list2 = xufVar.zzg(list2.size() + size);
                    axf.i(obj, j, list2);
                }
            }
            list2 = kvfVar;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        axf.i(obj, j, list);
    }
}
