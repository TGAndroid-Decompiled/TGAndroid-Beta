package defpackage;

import java.util.Iterator;
public final class e7e extends k4e {
    public final transient o7e h;
    public final transient i7e n;

    public e7e(o7e o7eVar, i7e i7eVar) {
        super((byte) 1);
        this.h = o7eVar;
        this.n = i7eVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
