package defpackage;

import java.util.Iterator;
public final class ltg extends rqg {
    public final transient vtg h;
    public final transient ptg n;

    public ltg(vtg vtgVar, ptg ptgVar) {
        super((byte) 1);
        this.h = vtgVar;
        this.n = ptgVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
