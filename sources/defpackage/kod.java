package defpackage;

import java.util.Iterator;
public final class kod extends ond {
    public final transient sod r;
    public final transient pod s;

    public kod(sod sodVar, pod podVar) {
        super((byte) 2);
        this.r = sodVar;
        this.s = podVar;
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
