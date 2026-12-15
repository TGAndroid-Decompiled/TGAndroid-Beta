package defpackage;

import java.util.Iterator;
public final class eme extends hke {
    public final transient qme s;
    public final transient kme w;

    public eme(qme qmeVar, kme kmeVar) {
        super((byte) 5);
        this.s = qmeVar;
        this.w = kmeVar;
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
