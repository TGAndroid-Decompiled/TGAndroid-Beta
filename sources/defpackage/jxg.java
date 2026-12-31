package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class jxg extends bwg implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient jxg w;

    public jxg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static nzg E(Comparator comparator) {
        if (qyg.b != comparator) {
            stg stgVar = mvg.n;
            return new nzg(czg.w, comparator);
        }
        return nzg.y;
    }

    @Override
    public final jxg descendingSet() {
        nzg nzgVar = this.w;
        if (nzgVar == null) {
            nzg nzgVar2 = (nzg) this;
            Comparator reverseOrder = Collections.reverseOrder(nzgVar2.s);
            if (nzgVar2.isEmpty()) {
                nzgVar = E(reverseOrder);
            } else {
                nzgVar = new nzg(nzgVar2.x.y(), reverseOrder);
            }
            this.w = nzgVar;
            nzgVar.w = this;
        }
        return nzgVar;
    }

    @Override
    public final nzg subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            nzg nzgVar = (nzg) this;
            nzg H = nzgVar.H(nzgVar.G(obj, z), nzgVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        h58.d();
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
        nzg nzgVar = (nzg) this;
        return nzgVar.H(0, nzgVar.F(obj, false));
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
        nzg nzgVar = (nzg) this;
        return nzgVar.H(nzgVar.G(obj, true), nzgVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        nzg nzgVar = (nzg) this;
        return nzgVar.H(0, nzgVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        nzg nzgVar = (nzg) this;
        return nzgVar.H(nzgVar.G(obj, z), nzgVar.x.size());
    }
}
