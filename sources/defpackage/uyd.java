package defpackage;

import java.util.Iterator;
public final class uyd extends yxd {
    public final transient bzd r;
    public final transient yyd s;

    public uyd(bzd bzdVar, yyd yydVar) {
        super((byte) 2);
        this.r = bzdVar;
        this.s = yydVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
