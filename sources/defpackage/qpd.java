package defpackage;

import java.util.Iterator;
public final class qpd extends gmd {
    public final transient wpd h;
    public final transient tpd n;

    public qpd(wpd wpdVar, tpd tpdVar) {
        super((byte) 0);
        this.h = wpdVar;
        this.n = tpdVar;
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
