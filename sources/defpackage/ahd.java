package defpackage;

import java.util.Iterator;
public final class ahd extends qsf {
    public final transient mhd h;
    public final transient chd n;

    public ahd(mhd mhdVar, chd chdVar) {
        super((byte) 3);
        this.h = mhdVar;
        this.n = chdVar;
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
