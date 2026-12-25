package defpackage;

import java.util.Iterator;
public final class n8g extends w3g {
    public final transient d9g h;
    public final transient w8g n;

    public n8g(d9g d9gVar, w8g w8gVar) {
        super((byte) 2);
        this.h = d9gVar;
        this.n = w8gVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
