package defpackage;

import java.util.Iterator;
public final class vrg extends nog {
    public final transient bsg h;
    public final transient yrg n;

    public vrg(bsg bsgVar, yrg yrgVar) {
        super((byte) 0);
        this.h = bsgVar;
        this.n = yrgVar;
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
