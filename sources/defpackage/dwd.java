package defpackage;

import java.util.AbstractMap;
public final class dwd extends bvd {
    public final jwd r;

    public dwd(jwd jwdVar) {
        super((byte) 4);
        this.r = jwdVar;
    }

    @Override
    public final Object get(int i) {
        rwd rwdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(rwdVar.c.x.get(i), rwdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
