package defpackage;

import java.util.Iterator;
public final class srd extends wqd {
    public final transient asd r;
    public final transient xrd s;

    public srd(asd asdVar, xrd xrdVar) {
        super((byte) 2);
        this.r = asdVar;
        this.s = xrdVar;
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
