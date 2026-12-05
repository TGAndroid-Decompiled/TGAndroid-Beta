package defpackage;

import java.util.Iterator;
public final class vsd extends cqd {
    public final transient ftd h;
    public final transient zsd n;

    public vsd(ftd ftdVar, zsd zsdVar) {
        super((byte) 1);
        this.h = ftdVar;
        this.n = zsdVar;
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
