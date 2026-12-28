package defpackage;

import java.util.Iterator;
public final class kji extends tei {
    public final transient aki h;
    public final transient tji n;

    public kji(aki akiVar, tji tjiVar) {
        super((byte) 2);
        this.h = akiVar;
        this.n = tjiVar;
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
