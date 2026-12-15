package defpackage;

import java.util.Iterator;
public final class lld extends bxf {
    public final transient xld h;
    public final transient nld n;

    public lld(xld xldVar, nld nldVar) {
        super((byte) 3);
        this.h = xldVar;
        this.n = nldVar;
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
