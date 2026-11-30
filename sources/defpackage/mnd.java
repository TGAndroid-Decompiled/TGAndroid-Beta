package defpackage;

import java.util.Iterator;
public final class mnd extends dkd {
    public final transient snd h;
    public final transient pnd n;

    public mnd(snd sndVar, pnd pndVar) {
        super((byte) 0);
        this.h = sndVar;
        this.n = pndVar;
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
