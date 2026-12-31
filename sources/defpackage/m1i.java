package defpackage;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
public abstract class m1i {
    public static boolean a(Iterable iterable, xo8 xo8Var) {
        Iterator it = iterable.iterator();
        a7i.l(xo8Var, "predicate");
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (xo8Var.apply(it.next())) {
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
                return vp1.n(1, list);
            }
            c85.o();
            return null;
        } else if (iterable instanceof SortedSet) {
            return ((SortedSet) iterable).last();
        } else {
            Iterator it = iterable.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            return next;
        }
    }

    public static void d(List list, xo8 xo8Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (xo8Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }
}
