package defpackage;

import java.util.Iterator;
public final class rvd extends ysd {
    public final transient bwd h;
    public final transient vvd n;

    public rvd(bwd bwdVar, vvd vvdVar) {
        super((byte) 1);
        this.h = bwdVar;
        this.n = vvdVar;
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
