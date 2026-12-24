package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class mce extends dbe implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient mce w;

    public mce(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ree E(Comparator comparator) {
        if (ude.b != comparator) {
            u8e u8eVar = oae.n;
            return new ree(gee.w, comparator);
        }
        return ree.y;
    }

    @Override
    public final mce descendingSet() {
        ree reeVar = this.w;
        if (reeVar == null) {
            ree reeVar2 = (ree) this;
            Comparator reverseOrder = Collections.reverseOrder(reeVar2.s);
            if (reeVar2.isEmpty()) {
                reeVar = E(reverseOrder);
            } else {
                reeVar = new ree(reeVar2.x.y(), reverseOrder);
            }
            this.w = reeVar;
            reeVar.w = this;
        }
        return reeVar;
    }

    @Override
    public final ree subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            ree reeVar = (ree) this;
            ree H = reeVar.H(reeVar.G(obj, z), reeVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        qf8.d();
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
        ree reeVar = (ree) this;
        return reeVar.H(0, reeVar.F(obj, false));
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
        ree reeVar = (ree) this;
        return reeVar.H(reeVar.G(obj, true), reeVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(0, reeVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ree reeVar = (ree) this;
        return reeVar.H(reeVar.G(obj, z), reeVar.x.size());
    }
}
