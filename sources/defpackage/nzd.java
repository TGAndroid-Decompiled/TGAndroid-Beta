package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class nzd extends eyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient nzd w;

    public nzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static q1e E(Comparator comparator) {
        if (u0e.b != comparator) {
            uvd uvdVar = oxd.n;
            return new q1e(g1e.w, comparator);
        }
        return q1e.y;
    }

    @Override
    public final nzd descendingSet() {
        q1e q1eVar = this.w;
        if (q1eVar == null) {
            q1e q1eVar2 = (q1e) this;
            Comparator reverseOrder = Collections.reverseOrder(q1eVar2.s);
            if (q1eVar2.isEmpty()) {
                q1eVar = E(reverseOrder);
            } else {
                q1eVar = new q1e(q1eVar2.x.y(), reverseOrder);
            }
            this.w = q1eVar;
            q1eVar.w = this;
        }
        return q1eVar;
    }

    @Override
    public final q1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            q1e q1eVar = (q1e) this;
            q1e H = q1eVar.H(q1eVar.G(obj, z), q1eVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        id8.h();
        return null;
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Comparator comparator() {
        return this.s;
    }

    @Override
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override
    public final java.util.SortedSet headSet(Object obj) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(0, q1eVar.F(obj, false));
    }

    @Override
    public abstract Object last();

    @Override
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final java.util.SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override
    public final java.util.SortedSet tailSet(Object obj) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(q1eVar.G(obj, true), q1eVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(0, q1eVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        q1e q1eVar = (q1e) this;
        return q1eVar.H(q1eVar.G(obj, z), q1eVar.x.size());
    }
}
