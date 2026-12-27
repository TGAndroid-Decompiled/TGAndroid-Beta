package defpackage;

import java.util.Iterator;
public final class eqf extends wmf {
    public final transient kqf h;
    public final transient hqf n;

    public eqf(kqf kqfVar, hqf hqfVar) {
        super((byte) 0);
        this.h = kqfVar;
        this.n = hqfVar;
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
