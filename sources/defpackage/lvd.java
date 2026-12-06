package defpackage;

import java.util.Iterator;
public final class lvd extends btd {
    public final transient uvd c;
    public final transient ovd d;

    public lvd(uvd uvdVar, ovd ovdVar) {
        this.c = uvdVar;
        this.d = ovdVar;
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
    public final jsd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
