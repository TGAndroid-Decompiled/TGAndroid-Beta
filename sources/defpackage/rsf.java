package defpackage;

import java.util.Iterator;
public final class rsf extends aof {
    public final transient htf h;
    public final transient atf n;

    public rsf(htf htfVar, atf atfVar) {
        super((byte) 2);
        this.h = htfVar;
        this.n = atfVar;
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
