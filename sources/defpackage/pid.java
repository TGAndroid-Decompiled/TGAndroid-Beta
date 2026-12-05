package defpackage;

import java.util.Iterator;
public final class pid extends guf {
    public final transient bjd h;
    public final transient rid n;

    public pid(bjd bjdVar, rid ridVar) {
        super((byte) 3);
        this.h = bjdVar;
        this.n = ridVar;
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
