package defpackage;

import java.util.Iterator;
public final class cze extends gxe {
    public final transient oze s;
    public final transient ize w;

    public cze(oze ozeVar, ize izeVar) {
        super((byte) 5);
        this.s = ozeVar;
        this.w = izeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
