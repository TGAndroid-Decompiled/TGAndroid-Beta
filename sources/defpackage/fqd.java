package defpackage;

import java.util.Iterator;
public final class fqd extends mnd {
    public final transient pqd h;
    public final transient jqd n;

    public fqd(pqd pqdVar, jqd jqdVar) {
        super((byte) 1);
        this.h = pqdVar;
        this.n = jqdVar;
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
