package defpackage;

import java.util.Iterator;
public final class n8e extends t5e {
    public final transient x8e h;
    public final transient r8e n;

    public n8e(x8e x8eVar, r8e r8eVar) {
        super((byte) 1);
        this.h = x8eVar;
        this.n = r8eVar;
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
