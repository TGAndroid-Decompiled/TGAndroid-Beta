package defpackage;

import java.util.Iterator;
public final class lrd extends bod {
    public final transient rrd h;
    public final transient ord n;

    public lrd(rrd rrdVar, ord ordVar) {
        super((byte) 0);
        this.h = rrdVar;
        this.n = ordVar;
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
