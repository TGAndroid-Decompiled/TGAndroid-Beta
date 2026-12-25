package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class ebe extends v9e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient ebe w;

    public ebe(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static jde E(Comparator comparator) {
        if (lce.b != comparator) {
            l7e l7eVar = f9e.n;
            return new jde(xce.w, comparator);
        }
        return jde.y;
    }

    @Override
    public final ebe descendingSet() {
        jde jdeVar = this.w;
        if (jdeVar == null) {
            jde jdeVar2 = (jde) this;
            Comparator reverseOrder = Collections.reverseOrder(jdeVar2.s);
            if (jdeVar2.isEmpty()) {
                jdeVar = E(reverseOrder);
            } else {
                jdeVar = new jde(jdeVar2.x.y(), reverseOrder);
            }
            this.w = jdeVar;
            jdeVar.w = this;
        }
        return jdeVar;
    }

    @Override
    public final jde subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            jde jdeVar = (jde) this;
            jde H = jdeVar.H(jdeVar.G(obj, z), jdeVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        qe8.d();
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
        jde jdeVar = (jde) this;
        return jdeVar.H(0, jdeVar.F(obj, false));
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
        jde jdeVar = (jde) this;
        return jdeVar.H(jdeVar.G(obj, true), jdeVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        jde jdeVar = (jde) this;
        return jdeVar.H(0, jdeVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        jde jdeVar = (jde) this;
        return jdeVar.H(jdeVar.G(obj, z), jdeVar.x.size());
    }
}
