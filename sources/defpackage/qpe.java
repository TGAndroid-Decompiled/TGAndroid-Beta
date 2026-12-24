package defpackage;

import java.util.Iterator;
public final class qpe extends une {
    public final transient cqe s;
    public final transient wpe w;

    public qpe(cqe cqeVar, wpe wpeVar) {
        super((byte) 5);
        this.s = cqeVar;
        this.w = wpeVar;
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
