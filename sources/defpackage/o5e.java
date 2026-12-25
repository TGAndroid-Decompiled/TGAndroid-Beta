package defpackage;

import java.util.Iterator;
public final class o5e extends g2e {
    public final transient u5e h;
    public final transient r5e n;

    public o5e(u5e u5eVar, r5e r5eVar) {
        super((byte) 0);
        this.h = u5eVar;
        this.n = r5eVar;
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
