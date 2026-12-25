package defpackage;

import java.util.Iterator;
public final class fxd extends m8g {
    public final transient qxd h;
    public final transient hxd n;

    public fxd(qxd qxdVar, hxd hxdVar) {
        super((byte) 3);
        this.h = qxdVar;
        this.n = hxdVar;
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
