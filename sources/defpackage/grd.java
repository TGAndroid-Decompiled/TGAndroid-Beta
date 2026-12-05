package defpackage;

import java.util.Iterator;
public final class grd extends wnd {
    public final transient mrd h;
    public final transient jrd n;

    public grd(mrd mrdVar, jrd jrdVar) {
        super((byte) 0);
        this.h = mrdVar;
        this.n = jrdVar;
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
