package defpackage;

import java.util.Iterator;
public final class c8g extends jji {
    public final transient n8g h;
    public final transient e8g n;

    public c8g(n8g n8gVar, e8g e8gVar) {
        super((byte) 3);
        this.h = n8gVar;
        this.n = e8gVar;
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
