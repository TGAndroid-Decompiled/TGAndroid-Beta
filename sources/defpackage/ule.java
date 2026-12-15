package defpackage;

import java.util.Iterator;
public final class ule extends xje {
    public final transient gme s;
    public final transient ame w;

    public ule(gme gmeVar, ame ameVar) {
        super((byte) 5);
        this.s = gmeVar;
        this.w = ameVar;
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
