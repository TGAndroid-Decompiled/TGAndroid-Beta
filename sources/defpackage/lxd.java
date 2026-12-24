package defpackage;

import java.util.Iterator;
public final class lxd extends bud {
    public final transient rxd h;
    public final transient oxd n;

    public lxd(rxd rxdVar, oxd oxdVar) {
        super((byte) 0);
        this.h = rxdVar;
        this.n = oxdVar;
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
