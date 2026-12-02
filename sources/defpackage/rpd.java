package defpackage;

import java.util.Iterator;
public final class rpd extends hmd {
    public final transient xpd h;
    public final transient upd n;

    public rpd(xpd xpdVar, upd updVar) {
        super((byte) 0);
        this.h = xpdVar;
        this.n = updVar;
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
