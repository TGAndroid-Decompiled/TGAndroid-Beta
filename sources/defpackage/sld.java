package defpackage;

import java.util.Iterator;
public final class sld extends wkd {
    public final transient amd r;
    public final transient xld s;

    public sld(amd amdVar, xld xldVar) {
        super((byte) 2);
        this.r = amdVar;
        this.s = xldVar;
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
