package defpackage;

import java.util.Iterator;
public final class nee extends rce {
    public final transient afe s;
    public final transient tee w;

    public nee(afe afeVar, tee teeVar) {
        super((byte) 5);
        this.s = afeVar;
        this.w = teeVar;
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
