package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class dzd extends uxd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient dzd w;

    public dzd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static g1e E(Comparator comparator) {
        if (k0e.b != comparator) {
            kvd kvdVar = exd.n;
            return new g1e(w0e.w, comparator);
        }
        return g1e.y;
    }

    @Override
    public final dzd descendingSet() {
        g1e g1eVar = this.w;
        if (g1eVar == null) {
            g1e g1eVar2 = (g1e) this;
            Comparator reverseOrder = Collections.reverseOrder(g1eVar2.s);
            if (g1eVar2.isEmpty()) {
                g1eVar = E(reverseOrder);
            } else {
                g1eVar = new g1e(g1eVar2.x.y(), reverseOrder);
            }
            this.w = g1eVar;
            g1eVar.w = this;
        }
        return g1eVar;
    }

    @Override
    public final g1e subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            g1e g1eVar = (g1e) this;
            g1e H = g1eVar.H(g1eVar.G(obj, z), g1eVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        fd8.h();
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
        g1e g1eVar = (g1e) this;
        return g1eVar.H(0, g1eVar.F(obj, false));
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
        g1e g1eVar = (g1e) this;
        return g1eVar.H(g1eVar.G(obj, true), g1eVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        g1e g1eVar = (g1e) this;
        return g1eVar.H(0, g1eVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        g1e g1eVar = (g1e) this;
        return g1eVar.H(g1eVar.G(obj, z), g1eVar.x.size());
    }
}
