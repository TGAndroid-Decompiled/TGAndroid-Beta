package defpackage;

import java.util.Iterator;
public final class orf extends xmf {
    public final transient esf h;
    public final transient xrf n;

    public orf(esf esfVar, xrf xrfVar) {
        super((byte) 2);
        this.h = esfVar;
        this.n = xrfVar;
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
