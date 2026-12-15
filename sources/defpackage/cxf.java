package defpackage;

import java.util.Iterator;
public final class cxf extends lsf {
    public final transient sxf h;
    public final transient lxf n;

    public cxf(sxf sxfVar, lxf lxfVar) {
        super((byte) 2);
        this.h = sxfVar;
        this.n = lxfVar;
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
