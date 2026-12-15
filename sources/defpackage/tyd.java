package defpackage;

import java.util.AbstractMap;
public final class tyd extends qxd {
    public final zyd r;

    public tyd(zyd zydVar) {
        super((byte) 4);
        this.r = zydVar;
    }

    @Override
    public final Object get(int i) {
        hzd hzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(hzdVar.c.x.get(i), hzdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
