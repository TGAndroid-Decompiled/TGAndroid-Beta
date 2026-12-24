package defpackage;

import java.util.Iterator;
public final class oyd extends v9g {
    public final transient zyd h;
    public final transient qyd n;

    public oyd(zyd zydVar, qyd qydVar) {
        super((byte) 3);
        this.h = zydVar;
        this.n = qydVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
