package defpackage;

import java.util.Iterator;
public final class i4e extends b1e {
    public final transient o4e h;
    public final transient l4e n;

    public i4e(o4e o4eVar, l4e l4eVar) {
        super((byte) 0);
        this.h = o4eVar;
        this.n = l4eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int f(Object[] objArr) {
        return this.n.f(objArr);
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
