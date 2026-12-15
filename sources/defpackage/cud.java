package defpackage;

import java.util.Iterator;
public final class cud extends tqd {
    public final transient iud h;
    public final transient fud n;

    public cud(iud iudVar, fud fudVar) {
        super((byte) 0);
        this.h = iudVar;
        this.n = fudVar;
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
