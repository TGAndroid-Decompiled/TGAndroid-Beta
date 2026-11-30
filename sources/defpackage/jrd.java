package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class jrd extends aqd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient jrd w;

    public jrd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static mtd E(Comparator comparator) {
        if (qsd.b != comparator) {
            rnd rndVar = lpd.n;
            return new mtd(ctd.w, comparator);
        }
        return mtd.y;
    }

    @Override
    public final jrd descendingSet() {
        mtd mtdVar = this.w;
        if (mtdVar == null) {
            mtd mtdVar2 = (mtd) this;
            Comparator reverseOrder = Collections.reverseOrder(mtdVar2.s);
            if (mtdVar2.isEmpty()) {
                mtdVar = E(reverseOrder);
            } else {
                mtdVar = new mtd(mtdVar2.x.y(), reverseOrder);
            }
            this.w = mtdVar;
            mtdVar.w = this;
        }
        return mtdVar;
    }

    @Override
    public final mtd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            mtd mtdVar = (mtd) this;
            mtd H = mtdVar.H(mtdVar.G(obj, z), mtdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        q09.c();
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
        mtd mtdVar = (mtd) this;
        return mtdVar.H(0, mtdVar.F(obj, false));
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
        mtd mtdVar = (mtd) this;
        return mtdVar.H(mtdVar.G(obj, true), mtdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        mtd mtdVar = (mtd) this;
        return mtdVar.H(0, mtdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        mtd mtdVar = (mtd) this;
        return mtdVar.H(mtdVar.G(obj, z), mtdVar.x.size());
    }
}
