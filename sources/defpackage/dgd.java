package defpackage;

import java.util.Iterator;
public final class dgd extends hfd {
    public final transient lgd r;
    public final transient igd s;

    public dgd(lgd lgdVar, igd igdVar) {
        super((byte) 2);
        this.r = lgdVar;
        this.s = igdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
