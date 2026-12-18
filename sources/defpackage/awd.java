package defpackage;

import java.util.Iterator;
public final class awd extends j7g {
    public final transient lwd h;
    public final transient cwd n;

    public awd(lwd lwdVar, cwd cwdVar) {
        super((byte) 3);
        this.h = lwdVar;
        this.n = cwdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int f(Object[] objArr) {
        return this.n.f(objArr);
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
