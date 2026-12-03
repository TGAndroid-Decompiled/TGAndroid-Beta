package defpackage;

import java.util.Iterator;
public final class qtd extends grd {
    public final transient ztd c;
    public final transient ttd d;

    public qtd(ztd ztdVar, ttd ttdVar) {
        this.c = ztdVar;
        this.d = ttdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.d.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final oqd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
