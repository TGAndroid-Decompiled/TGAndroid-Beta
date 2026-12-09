package defpackage;

import java.util.Iterator;
public final class jke extends mie {
    public final transient vke s;
    public final transient pke w;

    public jke(vke vkeVar, pke pkeVar) {
        super((byte) 5);
        this.s = vkeVar;
        this.w = pkeVar;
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
