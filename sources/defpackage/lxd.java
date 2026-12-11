package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class lxd extends cwd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient lxd w;

    public lxd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static nzd E(Comparator comparator) {
        if (syd.b != comparator) {
            ttd ttdVar = nvd.n;
            return new nzd(ezd.w, comparator);
        }
        return nzd.y;
    }

    @Override
    public final lxd descendingSet() {
        nzd nzdVar = this.w;
        if (nzdVar == null) {
            nzd nzdVar2 = (nzd) this;
            Comparator reverseOrder = Collections.reverseOrder(nzdVar2.s);
            if (nzdVar2.isEmpty()) {
                nzdVar = E(reverseOrder);
            } else {
                nzdVar = new nzd(nzdVar2.x.y(), reverseOrder);
            }
            this.w = nzdVar;
            nzdVar.w = this;
        }
        return nzdVar;
    }

    @Override
    public final nzd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            nzd nzdVar = (nzd) this;
            nzd H = nzdVar.H(nzdVar.G(obj, z), nzdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        dc8.i();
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
        nzd nzdVar = (nzd) this;
        return nzdVar.H(0, nzdVar.F(obj, false));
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
        nzd nzdVar = (nzd) this;
        return nzdVar.H(nzdVar.G(obj, true), nzdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        nzd nzdVar = (nzd) this;
        return nzdVar.H(0, nzdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        nzd nzdVar = (nzd) this;
        return nzdVar.H(nzdVar.G(obj, z), nzdVar.x.size());
    }
}
