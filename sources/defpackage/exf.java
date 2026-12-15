package defpackage;

import java.util.Iterator;
public final class exf extends nsf {
    public final transient uxf h;
    public final transient nxf n;

    public exf(uxf uxfVar, nxf nxfVar) {
        super((byte) 2);
        this.h = uxfVar;
        this.n = nxfVar;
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
