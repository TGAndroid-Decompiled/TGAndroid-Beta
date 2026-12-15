package defpackage;

import java.util.Iterator;
public final class ime extends lke {
    public final transient ume s;
    public final transient ome w;

    public ime(ume umeVar, ome omeVar) {
        super((byte) 5);
        this.s = umeVar;
        this.w = omeVar;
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
