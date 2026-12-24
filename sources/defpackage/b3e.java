package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class b3e extends s1e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient b3e w;

    public b3e(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static d5e E(Comparator comparator) {
        if (i4e.b != comparator) {
            izd izdVar = d1e.n;
            return new d5e(u4e.w, comparator);
        }
        return d5e.y;
    }

    @Override
    public final b3e descendingSet() {
        d5e d5eVar = this.w;
        if (d5eVar == null) {
            d5e d5eVar2 = (d5e) this;
            Comparator reverseOrder = Collections.reverseOrder(d5eVar2.s);
            if (d5eVar2.isEmpty()) {
                d5eVar = E(reverseOrder);
            } else {
                d5eVar = new d5e(d5eVar2.x.y(), reverseOrder);
            }
            this.w = d5eVar;
            d5eVar.w = this;
        }
        return d5eVar;
    }

    @Override
    public final d5e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            d5e d5eVar = (d5e) this;
            d5e H = d5eVar.H(d5eVar.G(obj, z), d5eVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        ze8.h();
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
        d5e d5eVar = (d5e) this;
        return d5eVar.H(0, d5eVar.F(obj, false));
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
        d5e d5eVar = (d5e) this;
        return d5eVar.H(d5eVar.G(obj, true), d5eVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        d5e d5eVar = (d5e) this;
        return d5eVar.H(0, d5eVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        d5e d5eVar = (d5e) this;
        return d5eVar.H(d5eVar.G(obj, z), d5eVar.x.size());
    }
}
