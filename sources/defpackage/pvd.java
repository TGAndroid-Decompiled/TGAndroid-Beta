package defpackage;

import java.util.Iterator;
public final class pvd extends wsd {
    public final transient zvd h;
    public final transient tvd n;

    public pvd(zvd zvdVar, tvd tvdVar) {
        super((byte) 1);
        this.h = zvdVar;
        this.n = tvdVar;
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
