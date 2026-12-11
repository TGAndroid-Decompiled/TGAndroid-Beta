package defpackage;

import java.util.Iterator;
public final class bke extends fie {
    public final transient nke s;
    public final transient hke w;

    public bke(nke nkeVar, hke hkeVar) {
        super((byte) 5);
        this.s = nkeVar;
        this.w = hkeVar;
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
