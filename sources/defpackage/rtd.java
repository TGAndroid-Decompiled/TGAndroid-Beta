package defpackage;

import java.util.Iterator;
public final class rtd extends hrd {
    public final transient aud c;
    public final transient utd d;

    public rtd(aud audVar, utd utdVar) {
        this.c = audVar;
        this.d = utdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.d.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final pqd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
