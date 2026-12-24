package defpackage;

import java.util.Iterator;
public final class bzd extends hwd {
    public final transient lzd h;
    public final transient fzd n;

    public bzd(lzd lzdVar, fzd fzdVar) {
        super((byte) 1);
        this.h = lzdVar;
        this.n = fzdVar;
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
