package defpackage;

import java.util.Iterator;
public final class lmd extends pld {
    public final transient tmd r;
    public final transient qmd s;

    public lmd(tmd tmdVar, qmd qmdVar) {
        super((byte) 2);
        this.r = tmdVar;
        this.s = qmdVar;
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
