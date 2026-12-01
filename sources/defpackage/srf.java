package defpackage;

import java.util.Iterator;
public final class srf extends bnf {
    public final transient isf h;
    public final transient bsf n;

    public srf(isf isfVar, bsf bsfVar) {
        super((byte) 2);
        this.h = isfVar;
        this.n = bsfVar;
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
