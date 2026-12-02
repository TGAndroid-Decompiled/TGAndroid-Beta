package defpackage;

import java.util.Iterator;
public final class ssf extends bof {
    public final transient itf h;
    public final transient btf n;

    public ssf(itf itfVar, btf btfVar) {
        super((byte) 2);
        this.h = itfVar;
        this.n = btfVar;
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
