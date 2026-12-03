package defpackage;

import java.util.Iterator;
public final class frd extends mod {
    public final transient prd h;
    public final transient jrd n;

    public frd(prd prdVar, jrd jrdVar) {
        super((byte) 1);
        this.h = prdVar;
        this.n = jrdVar;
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
