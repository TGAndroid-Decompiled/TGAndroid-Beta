package defpackage;

import java.util.Iterator;
public final class otd extends fqd {
    public final transient utd h;
    public final transient rtd n;

    public otd(utd utdVar, rtd rtdVar) {
        super((byte) 0);
        this.h = utdVar;
        this.n = rtdVar;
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
