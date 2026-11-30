package defpackage;

import java.util.Iterator;
public final class tfe extends xde {
    public final transient gge s;
    public final transient zfe w;

    public tfe(gge ggeVar, zfe zfeVar) {
        super((byte) 5);
        this.s = ggeVar;
        this.w = zfeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
