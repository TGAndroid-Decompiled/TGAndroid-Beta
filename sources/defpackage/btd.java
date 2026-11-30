package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class btd extends srd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient btd w;

    public btd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static evd E(Comparator comparator) {
        if (iud.b != comparator) {
            jpd jpdVar = drd.n;
            return new evd(uud.w, comparator);
        }
        return evd.y;
    }

    @Override
    public final btd descendingSet() {
        evd evdVar = this.w;
        if (evdVar == null) {
            evd evdVar2 = (evd) this;
            Comparator reverseOrder = Collections.reverseOrder(evdVar2.s);
            if (evdVar2.isEmpty()) {
                evdVar = E(reverseOrder);
            } else {
                evdVar = new evd(evdVar2.x.y(), reverseOrder);
            }
            this.w = evdVar;
            evdVar.w = this;
        }
        return evdVar;
    }

    @Override
    public final evd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            evd evdVar = (evd) this;
            evd H = evdVar.H(evdVar.G(obj, z), evdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        vd8.d();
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
        evd evdVar = (evd) this;
        return evdVar.H(0, evdVar.F(obj, false));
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
        evd evdVar = (evd) this;
        return evdVar.H(evdVar.G(obj, true), evdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        evd evdVar = (evd) this;
        return evdVar.H(0, evdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        evd evdVar = (evd) this;
        return evdVar.H(evdVar.G(obj, z), evdVar.x.size());
    }
}
