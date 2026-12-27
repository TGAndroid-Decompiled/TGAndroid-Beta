package defpackage;

import java.util.Iterator;
public final class urf extends apf {
    public final transient esf h;
    public final transient yrf n;

    public urf(esf esfVar, yrf yrfVar) {
        super((byte) 1);
        this.h = esfVar;
        this.n = yrfVar;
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
