package defpackage;

import java.util.Iterator;
public final class cgd extends rrf {
    public final transient ogd h;
    public final transient egd n;

    public cgd(ogd ogdVar, egd egdVar) {
        super((byte) 3);
        this.h = ogdVar;
        this.n = egdVar;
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
