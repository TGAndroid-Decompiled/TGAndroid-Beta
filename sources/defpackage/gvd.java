package defpackage;

import java.util.Iterator;
public final class gvd extends wsd {
    public final transient pvd c;
    public final transient jvd d;

    public gvd(pvd pvdVar, jvd jvdVar) {
        this.c = pvdVar;
        this.d = jvdVar;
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
    public final esd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
