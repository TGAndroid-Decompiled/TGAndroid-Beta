package defpackage;

import java.util.Iterator;
public final class rsd extends gqd {
    public final transient atd c;
    public final transient usd d;

    public rsd(atd atdVar, usd usdVar) {
        this.c = atdVar;
        this.d = usdVar;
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
    public final opd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
