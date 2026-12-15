package defpackage;

import java.util.Iterator;
public final class cyd extends svd {
    public final transient myd c;
    public final transient gyd d;

    public cyd(myd mydVar, gyd gydVar) {
        this.c = mydVar;
        this.d = gydVar;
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
    public final avd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
