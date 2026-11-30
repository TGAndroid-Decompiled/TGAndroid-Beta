package defpackage;

import java.util.Iterator;
public final class gdd extends wof {
    public final transient sdd h;
    public final transient idd n;

    public gdd(sdd sddVar, idd iddVar) {
        super((byte) 3);
        this.h = sddVar;
        this.n = iddVar;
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
