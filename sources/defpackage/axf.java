package defpackage;

import java.util.Iterator;
public final class axf extends jsf {
    public final transient qxf h;
    public final transient jxf n;

    public axf(qxf qxfVar, jxf jxfVar) {
        super((byte) 2);
        this.h = qxfVar;
        this.n = jxfVar;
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
