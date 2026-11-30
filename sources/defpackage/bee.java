package defpackage;

import java.util.Iterator;
public final class bee extends dce {
    public final transient nee s;
    public final transient hee w;

    public bee(nee neeVar, hee heeVar) {
        super((byte) 5);
        this.s = neeVar;
        this.w = heeVar;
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
