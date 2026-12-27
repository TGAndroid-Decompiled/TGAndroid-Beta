package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class uvf extends luf implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient uvf w;

    public uvf(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static yxf E(Comparator comparator) {
        if (bxf.b != comparator) {
            bsf bsfVar = vtf.n;
            return new yxf(nxf.w, comparator);
        }
        return yxf.y;
    }

    @Override
    public final uvf descendingSet() {
        yxf yxfVar = this.w;
        if (yxfVar == null) {
            yxf yxfVar2 = (yxf) this;
            Comparator reverseOrder = Collections.reverseOrder(yxfVar2.s);
            if (yxfVar2.isEmpty()) {
                yxfVar = E(reverseOrder);
            } else {
                yxfVar = new yxf(yxfVar2.x.y(), reverseOrder);
            }
            this.w = yxfVar;
            yxfVar.w = this;
        }
        return yxfVar;
    }

    @Override
    public final yxf subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            yxf yxfVar = (yxf) this;
            yxf H = yxfVar.H(yxfVar.G(obj, z), yxfVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        lf8.d();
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
        yxf yxfVar = (yxf) this;
        return yxfVar.H(0, yxfVar.F(obj, false));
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
        yxf yxfVar = (yxf) this;
        return yxfVar.H(yxfVar.G(obj, true), yxfVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        yxf yxfVar = (yxf) this;
        return yxfVar.H(0, yxfVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        yxf yxfVar = (yxf) this;
        return yxfVar.H(yxfVar.G(obj, z), yxfVar.x.size());
    }
}
