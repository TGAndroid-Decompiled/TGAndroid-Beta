package defpackage;

import java.util.Iterator;
public final class dth extends loh {
    public final transient tth h;
    public final transient mth n;

    public dth(tth tthVar, mth mthVar) {
        super((byte) 2);
        this.h = tthVar;
        this.n = mthVar;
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
