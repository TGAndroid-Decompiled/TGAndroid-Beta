package defpackage;

import java.util.Iterator;
public final class gvf extends oqf {
    public final transient wvf h;
    public final transient pvf n;

    public gvf(wvf wvfVar, pvf pvfVar) {
        super((byte) 2);
        this.h = wvfVar;
        this.n = pvfVar;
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
