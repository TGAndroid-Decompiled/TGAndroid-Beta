package defpackage;

import java.util.Iterator;
public final class cqd extends jnd {
    public final transient mqd h;
    public final transient gqd n;

    public cqd(mqd mqdVar, gqd gqdVar) {
        super((byte) 1);
        this.h = mqdVar;
        this.n = gqdVar;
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
