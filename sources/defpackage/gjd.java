package defpackage;

import java.util.Iterator;
public final class gjd extends xuf {
    public final transient sjd h;
    public final transient ijd n;

    public gjd(sjd sjdVar, ijd ijdVar) {
        super((byte) 3);
        this.h = sjdVar;
        this.n = ijdVar;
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
