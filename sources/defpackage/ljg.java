package defpackage;

import java.util.Iterator;
public final class ljg extends oui {
    public final transient wjg h;
    public final transient njg n;

    public ljg(wjg wjgVar, njg njgVar) {
        super((byte) 3);
        this.h = wjgVar;
        this.n = njgVar;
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
