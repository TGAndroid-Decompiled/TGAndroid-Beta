package defpackage;

import java.util.Iterator;
public final class std extends zqd {
    public final transient cud h;
    public final transient wtd n;

    public std(cud cudVar, wtd wtdVar) {
        super((byte) 1);
        this.h = cudVar;
        this.n = wtdVar;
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
