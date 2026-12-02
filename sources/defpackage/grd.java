package defpackage;

import java.util.Iterator;
public final class grd extends nod {
    public final transient qrd h;
    public final transient krd n;

    public grd(qrd qrdVar, krd krdVar) {
        super((byte) 1);
        this.h = qrdVar;
        this.n = krdVar;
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
