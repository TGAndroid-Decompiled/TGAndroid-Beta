package defpackage;

import java.util.AbstractMap;
public final class nqd extends lpd {
    public final tqd r;

    public nqd(tqd tqdVar) {
        super((byte) 4);
        this.r = tqdVar;
    }

    @Override
    public final Object get(int i) {
        brd brdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(brdVar.c.x.get(i), brdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
