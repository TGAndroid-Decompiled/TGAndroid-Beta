package defpackage;

import java.util.Iterator;
public final class n1e extends czd {
    public final transient w1e c;
    public final transient q1e d;

    public n1e(w1e w1eVar, q1e q1eVar) {
        this.c = w1eVar;
        this.d = q1eVar;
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
    public final jyd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
