package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class fud extends wsd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient fud w;

    public fud(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static hwd E(Comparator comparator) {
        if (mvd.b != comparator) {
            mqd mqdVar = gsd.n;
            return new hwd(yvd.w, comparator);
        }
        return hwd.y;
    }

    @Override
    public final fud descendingSet() {
        hwd hwdVar = this.w;
        if (hwdVar == null) {
            hwd hwdVar2 = (hwd) this;
            Comparator reverseOrder = Collections.reverseOrder(hwdVar2.s);
            if (hwdVar2.isEmpty()) {
                hwdVar = E(reverseOrder);
            } else {
                hwdVar = new hwd(hwdVar2.x.y(), reverseOrder);
            }
            this.w = hwdVar;
            hwdVar.w = this;
        }
        return hwdVar;
    }

    @Override
    public final hwd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            hwd hwdVar = (hwd) this;
            hwd H = hwdVar.H(hwdVar.G(obj, z), hwdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        ze8.d();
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
        hwd hwdVar = (hwd) this;
        return hwdVar.H(0, hwdVar.F(obj, false));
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
        hwd hwdVar = (hwd) this;
        return hwdVar.H(hwdVar.G(obj, true), hwdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        hwd hwdVar = (hwd) this;
        return hwdVar.H(0, hwdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        hwd hwdVar = (hwd) this;
        return hwdVar.H(hwdVar.G(obj, z), hwdVar.x.size());
    }
}
