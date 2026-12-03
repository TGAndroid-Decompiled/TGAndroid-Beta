package defpackage;

import java.util.Iterator;
public final class vhe extends yfe {
    public final transient hie s;
    public final transient bie w;

    public vhe(hie hieVar, bie bieVar) {
        super((byte) 5);
        this.s = hieVar;
        this.w = bieVar;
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
