package defpackage;

import java.util.Iterator;
public final class gqd extends nnd {
    public final transient qqd h;
    public final transient kqd n;

    public gqd(qqd qqdVar, kqd kqdVar) {
        super((byte) 1);
        this.h = qqdVar;
        this.n = kqdVar;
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
