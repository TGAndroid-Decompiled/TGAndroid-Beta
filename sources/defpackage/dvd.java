package defpackage;

import java.util.Iterator;
public final class dvd extends ksd {
    public final transient nvd h;
    public final transient hvd n;

    public dvd(nvd nvdVar, hvd hvdVar) {
        super((byte) 1);
        this.h = nvdVar;
        this.n = hvdVar;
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
