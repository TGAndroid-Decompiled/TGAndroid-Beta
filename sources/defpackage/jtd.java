package defpackage;

import java.util.AbstractMap;
public final class jtd extends gsd {
    public final ptd r;

    public jtd(ptd ptdVar) {
        super((byte) 4);
        this.r = ptdVar;
    }

    @Override
    public final Object get(int i) {
        xtd xtdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(xtdVar.c.x.get(i), xtdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
