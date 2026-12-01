package defpackage;

import java.util.Iterator;
public final class nod extends dld {
    public final transient tod h;
    public final transient qod n;

    public nod(tod todVar, qod qodVar) {
        super((byte) 0);
        this.h = todVar;
        this.n = qodVar;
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
