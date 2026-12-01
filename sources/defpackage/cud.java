package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class cud extends tsd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient cud w;

    public cud(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ewd E(Comparator comparator) {
        if (jvd.b != comparator) {
            jqd jqdVar = dsd.n;
            return new ewd(vvd.w, comparator);
        }
        return ewd.y;
    }

    @Override
    public final cud descendingSet() {
        ewd ewdVar = this.w;
        if (ewdVar == null) {
            ewd ewdVar2 = (ewd) this;
            Comparator reverseOrder = Collections.reverseOrder(ewdVar2.s);
            if (ewdVar2.isEmpty()) {
                ewdVar = E(reverseOrder);
            } else {
                ewdVar = new ewd(ewdVar2.x.y(), reverseOrder);
            }
            this.w = ewdVar;
            ewdVar.w = this;
        }
        return ewdVar;
    }

    @Override
    public final ewd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            ewd ewdVar = (ewd) this;
            ewd H = ewdVar.H(ewdVar.G(obj, z), ewdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        we8.d();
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
        ewd ewdVar = (ewd) this;
        return ewdVar.H(0, ewdVar.F(obj, false));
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
        ewd ewdVar = (ewd) this;
        return ewdVar.H(ewdVar.G(obj, true), ewdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ewd ewdVar = (ewd) this;
        return ewdVar.H(0, ewdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ewd ewdVar = (ewd) this;
        return ewdVar.H(ewdVar.G(obj, z), ewdVar.x.size());
    }
}
