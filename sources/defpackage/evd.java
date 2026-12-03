package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class evd extends vtd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient evd w;

    public evd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static hxd E(Comparator comparator) {
        if (lwd.b != comparator) {
            mrd mrdVar = gtd.n;
            return new hxd(xwd.w, comparator);
        }
        return hxd.y;
    }

    @Override
    public final evd descendingSet() {
        hxd hxdVar = this.w;
        if (hxdVar == null) {
            hxd hxdVar2 = (hxd) this;
            Comparator reverseOrder = Collections.reverseOrder(hxdVar2.s);
            if (hxdVar2.isEmpty()) {
                hxdVar = E(reverseOrder);
            } else {
                hxdVar = new hxd(hxdVar2.x.y(), reverseOrder);
            }
            this.w = hxdVar;
            hxdVar.w = this;
        }
        return hxdVar;
    }

    @Override
    public final hxd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            hxd hxdVar = (hxd) this;
            hxd H = hxdVar.H(hxdVar.G(obj, z), hxdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        yf8.d();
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
        hxd hxdVar = (hxd) this;
        return hxdVar.H(0, hxdVar.F(obj, false));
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
        hxd hxdVar = (hxd) this;
        return hxdVar.H(hxdVar.G(obj, true), hxdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        hxd hxdVar = (hxd) this;
        return hxdVar.H(0, hxdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        hxd hxdVar = (hxd) this;
        return hxdVar.H(hxdVar.G(obj, z), hxdVar.x.size());
    }
}
