package defpackage;

import java.util.Iterator;
public final class pkf extends tjf {
    public final transient wkf r;
    public final transient tkf s;

    public pkf(wkf wkfVar, tkf tkfVar) {
        super((byte) 2);
        this.r = wkfVar;
        this.s = tkfVar;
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
