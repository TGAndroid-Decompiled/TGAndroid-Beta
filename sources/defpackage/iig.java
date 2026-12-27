package defpackage;

import java.util.Iterator;
public final class iig extends mgg {
    public final transient uig s;
    public final transient oig w;

    public iig(uig uigVar, oig oigVar) {
        super((byte) 5);
        this.s = uigVar;
        this.w = oigVar;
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
