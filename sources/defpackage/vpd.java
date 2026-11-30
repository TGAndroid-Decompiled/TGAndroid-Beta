package defpackage;

import java.util.Iterator;
public final class vpd extends lnd {
    public final transient eqd c;
    public final transient ypd d;

    public vpd(eqd eqdVar, ypd ypdVar) {
        this.c = eqdVar;
        this.d = ypdVar;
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
    public final smd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
