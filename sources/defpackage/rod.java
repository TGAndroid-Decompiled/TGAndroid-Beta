package defpackage;

import java.util.Iterator;
public final class rod extends hld {
    public final transient xod h;
    public final transient uod n;

    public rod(xod xodVar, uod uodVar) {
        super((byte) 0);
        this.h = xodVar;
        this.n = uodVar;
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
