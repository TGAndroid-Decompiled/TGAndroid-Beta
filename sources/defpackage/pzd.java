package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class pzd extends gyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient pzd w;

    public pzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static s1e E(Comparator comparator) {
        if (w0e.b != comparator) {
            wvd wvdVar = qxd.n;
            return new s1e(i1e.w, comparator);
        }
        return s1e.y;
    }

    @Override
    public final pzd descendingSet() {
        s1e s1eVar = this.w;
        if (s1eVar == null) {
            s1e s1eVar2 = (s1e) this;
            Comparator reverseOrder = Collections.reverseOrder(s1eVar2.s);
            if (s1eVar2.isEmpty()) {
                s1eVar = E(reverseOrder);
            } else {
                s1eVar = new s1e(s1eVar2.x.y(), reverseOrder);
            }
            this.w = s1eVar;
            s1eVar.w = this;
        }
        return s1eVar;
    }

    @Override
    public final s1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            s1e s1eVar = (s1e) this;
            s1e H = s1eVar.H(s1eVar.G(obj, z), s1eVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        jd8.h();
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
        s1e s1eVar = (s1e) this;
        return s1eVar.H(0, s1eVar.F(obj, false));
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
        s1e s1eVar = (s1e) this;
        return s1eVar.H(s1eVar.G(obj, true), s1eVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        s1e s1eVar = (s1e) this;
        return s1eVar.H(0, s1eVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        s1e s1eVar = (s1e) this;
        return s1eVar.H(s1eVar.G(obj, z), s1eVar.x.size());
    }
}
