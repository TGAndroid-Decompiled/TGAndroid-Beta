package defpackage;

import java.util.Iterator;
public final class hqd extends xnd {
    public final transient qqd c;
    public final transient kqd d;

    public hqd(qqd qqdVar, kqd kqdVar) {
        this.c = qqdVar;
        this.d = kqdVar;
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
    public final end k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
