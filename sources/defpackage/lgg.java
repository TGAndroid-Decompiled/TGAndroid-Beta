package defpackage;

import java.util.Iterator;
public final class lgg extends edg {
    public final transient rgg h;
    public final transient ogg n;

    public lgg(rgg rggVar, ogg oggVar) {
        super((byte) 0);
        this.h = rggVar;
        this.n = oggVar;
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
