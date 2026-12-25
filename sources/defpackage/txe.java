package defpackage;

import java.util.Iterator;
public final class txe extends xve {
    public final transient fye s;
    public final transient zxe w;

    public txe(fye fyeVar, zxe zxeVar) {
        super((byte) 5);
        this.s = fyeVar;
        this.w = zxeVar;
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
