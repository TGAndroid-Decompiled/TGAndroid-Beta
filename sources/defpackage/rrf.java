package defpackage;

import java.util.Iterator;
public final class rrf extends anf {
    public final transient hsf h;
    public final transient asf n;

    public rrf(hsf hsfVar, asf asfVar) {
        super((byte) 2);
        this.h = hsfVar;
        this.n = asfVar;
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
