package defpackage;

import java.util.Iterator;
public final class m0g extends vvf {
    public final transient c1g h;
    public final transient v0g n;

    public m0g(c1g c1gVar, v0g v0gVar) {
        super((byte) 2);
        this.h = c1gVar;
        this.n = v0gVar;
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
