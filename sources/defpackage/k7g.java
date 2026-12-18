package defpackage;

import java.util.Iterator;
public final class k7g extends t2g {
    public final transient a8g h;
    public final transient t7g n;

    public k7g(a8g a8gVar, t7g t7gVar) {
        super((byte) 2);
        this.h = a8gVar;
        this.n = t7gVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int f(Object[] objArr) {
        return this.n.f(objArr);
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
