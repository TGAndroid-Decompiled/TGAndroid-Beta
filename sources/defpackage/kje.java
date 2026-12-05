package defpackage;

import java.util.Iterator;
public final class kje extends ohe {
    public final transient wje s;
    public final transient qje w;

    public kje(wje wjeVar, qje qjeVar) {
        super((byte) 5);
        this.s = wjeVar;
        this.w = qjeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
