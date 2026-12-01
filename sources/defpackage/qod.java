package defpackage;

import java.util.Iterator;
public final class qod extends gld {
    public final transient wod h;
    public final transient tod n;

    public qod(wod wodVar, tod todVar) {
        super((byte) 0);
        this.h = wodVar;
        this.n = todVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.n.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.n.listIterator(0);
    }

    @Override
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
