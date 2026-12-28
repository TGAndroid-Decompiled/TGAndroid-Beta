package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class bmg extends skg implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient bmg w;

    public bmg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static fog E(Comparator comparator) {
        if (ing.b != comparator) {
            jig jigVar = dkg.n;
            return new fog(ung.w, comparator);
        }
        return fog.y;
    }

    @Override
    public final bmg descendingSet() {
        fog fogVar = this.w;
        if (fogVar == null) {
            fog fogVar2 = (fog) this;
            Comparator reverseOrder = Collections.reverseOrder(fogVar2.s);
            if (fogVar2.isEmpty()) {
                fogVar = E(reverseOrder);
            } else {
                fogVar = new fog(fogVar2.x.y(), reverseOrder);
            }
            this.w = fogVar;
            fogVar.w = this;
        }
        return fogVar;
    }

    @Override
    public final fog subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            fog fogVar = (fog) this;
            fog H = fogVar.H(fogVar.G(obj, z), fogVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        q78.d();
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
        fog fogVar = (fog) this;
        return fogVar.H(0, fogVar.F(obj, false));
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
        fog fogVar = (fog) this;
        return fogVar.H(fogVar.G(obj, true), fogVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        fog fogVar = (fog) this;
        return fogVar.H(0, fogVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        fog fogVar = (fog) this;
        return fogVar.H(fogVar.G(obj, z), fogVar.x.size());
    }
}
