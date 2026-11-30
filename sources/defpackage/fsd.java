package defpackage;

import java.util.AbstractMap;
public final class fsd extends drd {
    public final lsd r;

    public fsd(lsd lsdVar) {
        super((byte) 4);
        this.r = lsdVar;
    }

    @Override
    public final Object get(int i) {
        tsd tsdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(tsdVar.c.x.get(i), tsdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
