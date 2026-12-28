package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
public abstract class pph {
    public static boolean a(Iterable iterable, cs8 cs8Var) {
        Iterator it = iterable.iterator();
        evh.l(cs8Var, "predicate");
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (cs8Var.apply(it.next())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return false;
        }
        return true;
    }

    public static Object b(AbstractCollection abstractCollection, Object obj) {
        Iterator it = abstractCollection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return obj;
    }

    public static Object c(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (!list.isEmpty()) {
                return mq1.n(1, list);
            }
            ua5.n();
            return null;
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static void d(List list, cs8 cs8Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (cs8Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }
}
