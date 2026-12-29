package defpackage;

import java.util.Iterator;
public final class qeg extends udg {
    public final transient xeg r;
    public final transient ueg s;

    public qeg(xeg xegVar, ueg uegVar) {
        super((byte) 2);
        this.r = xegVar;
        this.s = uegVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
