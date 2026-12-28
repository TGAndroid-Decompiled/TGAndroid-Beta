package defpackage;

import java.util.Iterator;
public final class q8h extends u6h {
    public final transient c9h s;
    public final transient w8h w;

    public q8h(c9h c9hVar, w8h w8hVar) {
        super((byte) 5);
        this.s = c9hVar;
        this.w = w8hVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
