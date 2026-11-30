package defpackage;

import java.util.Iterator;
public final class cpd extends imd {
    public final transient mpd h;
    public final transient gpd n;

    public cpd(mpd mpdVar, gpd gpdVar) {
        super((byte) 1);
        this.h = mpdVar;
        this.n = gpdVar;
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
