package defpackage;

import java.util.Iterator;
public final class fkg extends ygg {
    public final transient lkg h;
    public final transient ikg n;

    public fkg(lkg lkgVar, ikg ikgVar) {
        super((byte) 0);
        this.h = lkgVar;
        this.n = ikgVar;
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
