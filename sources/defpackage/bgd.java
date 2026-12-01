package defpackage;

import java.util.Iterator;
public final class bgd extends qrf {
    public final transient ngd h;
    public final transient dgd n;

    public bgd(ngd ngdVar, dgd dgdVar) {
        super((byte) 3);
        this.h = ngdVar;
        this.n = dgdVar;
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
