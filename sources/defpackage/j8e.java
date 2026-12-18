package defpackage;

import java.util.Iterator;
public final class j8e extends z5e {
    public final transient s8e c;
    public final transient m8e d;

    public j8e(s8e s8eVar, m8e m8eVar) {
        this.c = s8eVar;
        this.d = m8eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int f(Object[] objArr) {
        return this.d.f(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final g5e k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
