package defpackage;

import java.util.Iterator;
public final class bhd extends rsf {
    public final transient nhd h;
    public final transient dhd n;

    public bhd(nhd nhdVar, dhd dhdVar) {
        super((byte) 3);
        this.h = nhdVar;
        this.n = dhdVar;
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
