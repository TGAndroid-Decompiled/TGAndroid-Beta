package defpackage;

import java.util.Iterator;
public final class fuf extends vrf {
    public final transient puf c;
    public final transient iuf d;

    public fuf(puf pufVar, iuf iufVar) {
        this.c = pufVar;
        this.d = iufVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.d.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final crf k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
