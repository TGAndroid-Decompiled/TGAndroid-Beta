package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class uwd extends lvd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient uwd w;

    public uwd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static xyd E(Comparator comparator) {
        if (byd.b != comparator) {
            ctd ctdVar = wud.n;
            return new xyd(nyd.w, comparator);
        }
        return xyd.y;
    }

    @Override
    public final uwd descendingSet() {
        xyd xydVar = this.w;
        if (xydVar == null) {
            xyd xydVar2 = (xyd) this;
            Comparator reverseOrder = Collections.reverseOrder(xydVar2.s);
            if (xydVar2.isEmpty()) {
                xydVar = E(reverseOrder);
            } else {
                xydVar = new xyd(xydVar2.x.y(), reverseOrder);
            }
            this.w = xydVar;
            xydVar.w = this;
        }
        return xydVar;
    }

    @Override
    public final xyd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            xyd xydVar = (xyd) this;
            xyd H = xydVar.H(xydVar.G(obj, z), xydVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        ab8.i();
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
        xyd xydVar = (xyd) this;
        return xydVar.H(0, xydVar.F(obj, false));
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
        xyd xydVar = (xyd) this;
        return xydVar.H(xydVar.G(obj, true), xydVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        xyd xydVar = (xyd) this;
        return xydVar.H(0, xydVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        xyd xydVar = (xyd) this;
        return xydVar.H(xydVar.G(obj, z), xydVar.x.size());
    }
}
