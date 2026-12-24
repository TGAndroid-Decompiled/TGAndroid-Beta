package defpackage;

import java.util.Iterator;
public final class i1e extends m0e {
    public final transient p1e r;
    public final transient m1e s;

    public i1e(p1e p1eVar, m1e m1eVar) {
        super((byte) 2);
        this.r = p1eVar;
        this.s = m1eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
