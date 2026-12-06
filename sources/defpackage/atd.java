package defpackage;

import java.util.Iterator;
public final class atd extends gqd {
    public final transient ktd h;
    public final transient etd n;

    public atd(ktd ktdVar, etd etdVar) {
        super((byte) 1);
        this.h = ktdVar;
        this.n = etdVar;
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
