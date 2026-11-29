package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class vrd extends mqd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient vrd w;

    public vrd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ytd E(Comparator comparator) {
        if (ctd.b != comparator) {
            dod dodVar = xpd.n;
            return new ytd(otd.w, comparator);
        }
        return ytd.y;
    }

    @Override
    public final vrd descendingSet() {
        ytd ytdVar = this.w;
        if (ytdVar == null) {
            ytd ytdVar2 = (ytd) this;
            Comparator reverseOrder = Collections.reverseOrder(ytdVar2.s);
            if (ytdVar2.isEmpty()) {
                ytdVar = E(reverseOrder);
            } else {
                ytdVar = new ytd(ytdVar2.x.y(), reverseOrder);
            }
            this.w = ytdVar;
            ytdVar.w = this;
        }
        return ytdVar;
    }

    @Override
    public final ytd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            ytd ytdVar = (ytd) this;
            ytd H = ytdVar.H(ytdVar.G(obj, z), ytdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        vr8.c();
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
        ytd ytdVar = (ytd) this;
        return ytdVar.H(0, ytdVar.F(obj, false));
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
        ytd ytdVar = (ytd) this;
        return ytdVar.H(ytdVar.G(obj, true), ytdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ytd ytdVar = (ytd) this;
        return ytdVar.H(0, ytdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ytd ytdVar = (ytd) this;
        return ytdVar.H(ytdVar.G(obj, z), ytdVar.x.size());
    }
}
