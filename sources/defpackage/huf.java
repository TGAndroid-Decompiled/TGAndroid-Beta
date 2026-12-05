package defpackage;

import java.util.Iterator;
public final class huf extends ppf {
    public final transient xuf h;
    public final transient quf n;

    public huf(xuf xufVar, quf qufVar) {
        super((byte) 2);
        this.h = xufVar;
        this.n = qufVar;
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
