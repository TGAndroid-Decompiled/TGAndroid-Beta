package defpackage;

import java.util.Iterator;
public final class gme extends jke {
    public final transient sme s;
    public final transient mme w;

    public gme(sme smeVar, mme mmeVar) {
        super((byte) 5);
        this.s = smeVar;
        this.w = mmeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
