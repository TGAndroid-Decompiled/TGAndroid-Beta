package defpackage;

import java.util.Iterator;
public final class nld extends rkd {
    public final transient vld r;
    public final transient sld s;

    public nld(vld vldVar, sld sldVar) {
        super((byte) 2);
        this.r = vldVar;
        this.s = sldVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
