package defpackage;

import java.util.Iterator;
public final class cig extends gfg {
    public final transient mig h;
    public final transient gig n;

    public cig(mig migVar, gig gigVar) {
        super((byte) 1);
        this.h = migVar;
        this.n = gigVar;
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
