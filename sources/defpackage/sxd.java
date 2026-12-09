package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class sxd extends jwd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient sxd w;

    public sxd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static uzd E(Comparator comparator) {
        if (zyd.b != comparator) {
            ztd ztdVar = tvd.n;
            return new uzd(lzd.w, comparator);
        }
        return uzd.y;
    }

    @Override
    public final sxd descendingSet() {
        uzd uzdVar = this.w;
        if (uzdVar == null) {
            uzd uzdVar2 = (uzd) this;
            Comparator reverseOrder = Collections.reverseOrder(uzdVar2.s);
            if (uzdVar2.isEmpty()) {
                uzdVar = E(reverseOrder);
            } else {
                uzdVar = new uzd(uzdVar2.x.y(), reverseOrder);
            }
            this.w = uzdVar;
            uzdVar.w = this;
        }
        return uzdVar;
    }

    @Override
    public final uzd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            uzd uzdVar = (uzd) this;
            uzd H = uzdVar.H(uzdVar.G(obj, z), uzdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        mc8.i();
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
        uzd uzdVar = (uzd) this;
        return uzdVar.H(0, uzdVar.F(obj, false));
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
        uzd uzdVar = (uzd) this;
        return uzdVar.H(uzdVar.G(obj, true), uzdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        uzd uzdVar = (uzd) this;
        return uzdVar.H(0, uzdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        uzd uzdVar = (uzd) this;
        return uzdVar.H(uzdVar.G(obj, z), uzdVar.x.size());
    }
}
