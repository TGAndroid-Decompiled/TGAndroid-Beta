package defpackage;

import java.util.Iterator;
public final class nld extends dxf {
    public final transient zld h;
    public final transient pld n;

    public nld(zld zldVar, pld pldVar) {
        super((byte) 3);
        this.h = zldVar;
        this.n = pldVar;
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
