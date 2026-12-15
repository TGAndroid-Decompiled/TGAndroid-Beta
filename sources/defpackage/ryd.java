package defpackage;

import java.util.AbstractMap;
public final class ryd extends oxd {
    public final xyd r;

    public ryd(xyd xydVar) {
        super((byte) 4);
        this.r = xydVar;
    }

    @Override
    public final Object get(int i) {
        fzd fzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(fzdVar.c.x.get(i), fzdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
