package defpackage;

import java.util.AbstractMap;
public final class qbe extends oae {
    public final wbe r;

    public qbe(wbe wbeVar) {
        super((byte) 4);
        this.r = wbeVar;
    }

    @Override
    public final Object get(int i) {
        ece eceVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(eceVar.c.x.get(i), eceVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
