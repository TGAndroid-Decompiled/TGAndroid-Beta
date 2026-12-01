package defpackage;

import java.util.Iterator;
public final class ssd extends hqd {
    public final transient btd c;
    public final transient vsd d;

    public ssd(btd btdVar, vsd vsdVar) {
        this.c = btdVar;
        this.d = vsdVar;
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
    public final ppd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
