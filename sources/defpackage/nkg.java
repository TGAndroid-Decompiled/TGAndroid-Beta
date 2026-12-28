package defpackage;

import java.util.Iterator;
public final class nkg extends dig {
    public final transient wkg c;
    public final transient qkg d;

    public nkg(wkg wkgVar, qkg qkgVar) {
        this.c = wkgVar;
        this.d = qkgVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.d.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final khg k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
