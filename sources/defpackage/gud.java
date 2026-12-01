package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class gud extends xsd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient gud w;

    public gud(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static iwd E(Comparator comparator) {
        if (nvd.b != comparator) {
            nqd nqdVar = hsd.n;
            return new iwd(zvd.w, comparator);
        }
        return iwd.y;
    }

    @Override
    public final gud descendingSet() {
        iwd iwdVar = this.w;
        if (iwdVar == null) {
            iwd iwdVar2 = (iwd) this;
            Comparator reverseOrder = Collections.reverseOrder(iwdVar2.s);
            if (iwdVar2.isEmpty()) {
                iwdVar = E(reverseOrder);
            } else {
                iwdVar = new iwd(iwdVar2.x.y(), reverseOrder);
            }
            this.w = iwdVar;
            iwdVar.w = this;
        }
        return iwdVar;
    }

    @Override
    public final iwd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            iwd iwdVar = (iwd) this;
            iwd H = iwdVar.H(iwdVar.G(obj, z), iwdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        af8.d();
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
        iwd iwdVar = (iwd) this;
        return iwdVar.H(0, iwdVar.F(obj, false));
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
        iwd iwdVar = (iwd) this;
        return iwdVar.H(iwdVar.G(obj, true), iwdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        iwd iwdVar = (iwd) this;
        return iwdVar.H(0, iwdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        iwd iwdVar = (iwd) this;
        return iwdVar.H(iwdVar.G(obj, z), iwdVar.x.size());
    }
}
