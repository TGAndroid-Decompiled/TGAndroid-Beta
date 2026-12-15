package defpackage;

import java.util.Iterator;
public final class nvd extends usd {
    public final transient xvd h;
    public final transient rvd n;

    public nvd(xvd xvdVar, rvd rvdVar) {
        super((byte) 1);
        this.h = xvdVar;
        this.n = rvdVar;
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
