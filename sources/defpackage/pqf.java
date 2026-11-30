package defpackage;

import java.util.Iterator;
public final class pqf extends ylf {
    public final transient frf h;
    public final transient yqf n;

    public pqf(frf frfVar, yqf yqfVar) {
        super((byte) 2);
        this.h = frfVar;
        this.n = yqfVar;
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
