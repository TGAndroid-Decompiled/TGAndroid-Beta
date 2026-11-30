package defpackage;

import java.util.Iterator;
public final class knd extends qkd {
    public final transient und h;
    public final transient ond n;

    public knd(und undVar, ond ondVar) {
        super((byte) 1);
        this.h = undVar;
        this.n = ondVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.n.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.n.listIterator(0);
    }

    @Override
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
