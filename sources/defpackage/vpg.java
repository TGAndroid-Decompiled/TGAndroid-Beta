package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class vpg extends mog implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient vpg w;

    public vpg(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static zrg E(Comparator comparator) {
        if (crg.b != comparator) {
            dmg dmgVar = xng.n;
            return new zrg(org.w, comparator);
        }
        return zrg.y;
    }

    @Override
    public final vpg descendingSet() {
        zrg zrgVar = this.w;
        if (zrgVar == null) {
            zrg zrgVar2 = (zrg) this;
            Comparator reverseOrder = Collections.reverseOrder(zrgVar2.s);
            if (zrgVar2.isEmpty()) {
                zrgVar = E(reverseOrder);
            } else {
                zrgVar = new zrg(zrgVar2.x.y(), reverseOrder);
            }
            this.w = zrgVar;
            zrgVar.w = this;
        }
        return zrgVar;
    }

    @Override
    public final zrg subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            zrg zrgVar = (zrg) this;
            zrg H = zrgVar.H(zrgVar.G(obj, z), zrgVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        s98.d();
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
        zrg zrgVar = (zrg) this;
        return zrgVar.H(0, zrgVar.F(obj, false));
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
        zrg zrgVar = (zrg) this;
        return zrgVar.H(zrgVar.G(obj, true), zrgVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        zrg zrgVar = (zrg) this;
        return zrgVar.H(0, zrgVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        zrg zrgVar = (zrg) this;
        return zrgVar.H(zrgVar.G(obj, z), zrgVar.x.size());
    }
}
