package defpackage;

import java.util.Iterator;
public final class sdd extends ipf {
    public final transient eed h;
    public final transient udd n;

    public sdd(eed eedVar, udd uddVar) {
        super((byte) 3);
        this.h = eedVar;
        this.n = uddVar;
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
