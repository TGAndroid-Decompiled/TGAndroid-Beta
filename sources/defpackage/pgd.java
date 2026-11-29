package defpackage;

import java.util.Iterator;
public final class pgd extends tfd {
    public final transient xgd r;
    public final transient ugd s;

    public pgd(xgd xgdVar, ugd ugdVar) {
        super((byte) 2);
        this.r = xgdVar;
        this.s = ugdVar;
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
