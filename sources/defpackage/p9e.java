package defpackage;

import java.util.Iterator;
public final class p9e extends f7e {
    public final transient z9e c;
    public final transient s9e d;

    public p9e(z9e z9eVar, s9e s9eVar) {
        this.c = z9eVar;
        this.d = s9eVar;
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
    public final m6e k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
