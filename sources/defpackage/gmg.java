package defpackage;

import java.util.Iterator;
public final class gmg extends jlg {
    public final transient nmg r;
    public final transient kmg s;

    public gmg(nmg nmgVar, kmg kmgVar) {
        super((byte) 2);
        this.r = nmgVar;
        this.s = kmgVar;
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
