package defpackage;

import java.util.Iterator;
public final class qwf extends zrf {
    public final transient gxf h;
    public final transient zwf n;

    public qwf(gxf gxfVar, zwf zwfVar) {
        super((byte) 2);
        this.h = gxfVar;
        this.n = zwfVar;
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
