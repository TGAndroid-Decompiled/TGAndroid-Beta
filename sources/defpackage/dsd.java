package defpackage;

import java.util.Iterator;
public final class dsd extends uod {
    public final transient jsd h;
    public final transient gsd n;

    public dsd(jsd jsdVar, gsd gsdVar) {
        super((byte) 0);
        this.h = jsdVar;
        this.n = gsdVar;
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
