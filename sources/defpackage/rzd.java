package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class rzd extends iyd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient rzd w;

    public rzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static u1e E(Comparator comparator) {
        if (y0e.b != comparator) {
            yvd yvdVar = sxd.n;
            return new u1e(k1e.w, comparator);
        }
        return u1e.y;
    }

    @Override
    public final rzd descendingSet() {
        u1e u1eVar = this.w;
        if (u1eVar == null) {
            u1e u1eVar2 = (u1e) this;
            Comparator reverseOrder = Collections.reverseOrder(u1eVar2.s);
            if (u1eVar2.isEmpty()) {
                u1eVar = E(reverseOrder);
            } else {
                u1eVar = new u1e(u1eVar2.x.y(), reverseOrder);
            }
            this.w = u1eVar;
            u1eVar.w = this;
        }
        return u1eVar;
    }

    @Override
    public final u1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            u1e u1eVar = (u1e) this;
            u1e H = u1eVar.H(u1eVar.G(obj, z), u1eVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        ld8.h();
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
        u1e u1eVar = (u1e) this;
        return u1eVar.H(0, u1eVar.F(obj, false));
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
        u1e u1eVar = (u1e) this;
        return u1eVar.H(u1eVar.G(obj, true), u1eVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        u1e u1eVar = (u1e) this;
        return u1eVar.H(0, u1eVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        u1e u1eVar = (u1e) this;
        return u1eVar.H(u1eVar.G(obj, z), u1eVar.x.size());
    }
}
