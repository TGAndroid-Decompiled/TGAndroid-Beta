package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
public final class uea extends tea implements SortedSet {
    @Override
    public final Comparator comparator() {
        return ((SortedSet) this.a).comparator();
    }

    @Override
    public final Object first() {
        Iterator it = this.a.iterator();
        it.getClass();
        xo8 xo8Var = this.b;
        xo8Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (xo8Var.apply(next)) {
                return next;
            }
        }
        c85.o();
        return null;
    }

    @Override
    public final SortedSet headSet(Object obj) {
        return new tea(((SortedSet) this.a).headSet(obj), this.b);
    }

    @Override
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.a;
        while (true) {
            Object last = sortedSet.last();
            if (this.b.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override
    public final SortedSet subSet(Object obj, Object obj2) {
        return new tea(((SortedSet) this.a).subSet(obj, obj2), this.b);
    }

    @Override
    public final SortedSet tailSet(Object obj) {
        return new tea(((SortedSet) this.a).tailSet(obj), this.b);
    }
}
