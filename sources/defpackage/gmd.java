package defpackage;

import java.util.Iterator;
public final class gmd extends xid {
    public final transient mmd h;
    public final transient jmd n;

    public gmd(mmd mmdVar, jmd jmdVar) {
        super((byte) 0);
        this.h = mmdVar;
        this.n = jmdVar;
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
