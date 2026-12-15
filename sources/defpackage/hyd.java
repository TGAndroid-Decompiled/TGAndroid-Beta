package defpackage;

import java.util.AbstractMap;
public final class hyd extends exd {
    public final nyd r;

    public hyd(nyd nydVar) {
        super((byte) 4);
        this.r = nydVar;
    }

    @Override
    public final Object get(int i) {
        vyd vydVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(vydVar.c.x.get(i), vydVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
