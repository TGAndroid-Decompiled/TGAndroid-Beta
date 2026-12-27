package defpackage;

import java.util.Iterator;
public final class vhf extends cth {
    public final transient gif h;
    public final transient xhf n;

    public vhf(gif gifVar, xhf xhfVar) {
        super((byte) 3);
        this.h = gifVar;
        this.n = xhfVar;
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
