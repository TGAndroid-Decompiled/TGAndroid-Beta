package defpackage;

import java.util.Iterator;
public final class jpf extends skf {
    public final transient zpf h;
    public final transient spf n;

    public jpf(zpf zpfVar, spf spfVar) {
        super((byte) 2);
        this.h = zpfVar;
        this.n = spfVar;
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
