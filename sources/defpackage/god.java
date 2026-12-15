package defpackage;

import java.util.Iterator;
public final class god extends knd {
    public final transient ood r;
    public final transient lod s;

    public god(ood oodVar, lod lodVar) {
        super((byte) 2);
        this.r = oodVar;
        this.s = lodVar;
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
