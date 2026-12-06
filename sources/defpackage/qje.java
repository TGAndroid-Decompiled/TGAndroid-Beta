package defpackage;

import java.util.Iterator;
public final class qje extends the {
    public final transient cke s;
    public final transient wje w;

    public qje(cke ckeVar, wje wjeVar) {
        super((byte) 5);
        this.s = ckeVar;
        this.w = wjeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
