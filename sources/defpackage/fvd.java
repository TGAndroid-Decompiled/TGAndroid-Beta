package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class fvd extends wtd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient fvd w;

    public fvd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ixd E(Comparator comparator) {
        if (mwd.b != comparator) {
            nrd nrdVar = htd.n;
            return new ixd(ywd.w, comparator);
        }
        return ixd.y;
    }

    @Override
    public final fvd descendingSet() {
        ixd ixdVar = this.w;
        if (ixdVar == null) {
            ixd ixdVar2 = (ixd) this;
            Comparator reverseOrder = Collections.reverseOrder(ixdVar2.s);
            if (ixdVar2.isEmpty()) {
                ixdVar = E(reverseOrder);
            } else {
                ixdVar = new ixd(ixdVar2.x.y(), reverseOrder);
            }
            this.w = ixdVar;
            ixdVar.w = this;
        }
        return ixdVar;
    }

    @Override
    public final ixd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            ixd ixdVar = (ixd) this;
            ixd H = ixdVar.H(ixdVar.G(obj, z), ixdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        zf8.d();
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
        ixd ixdVar = (ixd) this;
        return ixdVar.H(0, ixdVar.F(obj, false));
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
        ixd ixdVar = (ixd) this;
        return ixdVar.H(ixdVar.G(obj, true), ixdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ixd ixdVar = (ixd) this;
        return ixdVar.H(0, ixdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ixd ixdVar = (ixd) this;
        return ixdVar.H(ixdVar.G(obj, z), ixdVar.x.size());
    }
}
