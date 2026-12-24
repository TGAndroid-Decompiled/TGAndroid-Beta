package defpackage;

import java.util.Iterator;
public final class vod extends l0g {
    public final transient hpd h;
    public final transient xod n;

    public vod(hpd hpdVar, xod xodVar) {
        super((byte) 3);
        this.h = hpdVar;
        this.n = xodVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
