package defpackage;

import java.util.AbstractMap;
public final class iud extends gtd {
    public final oud r;

    public iud(oud oudVar) {
        super((byte) 4);
        this.r = oudVar;
    }

    @Override
    public final Object get(int i) {
        wud wudVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(wudVar.c.x.get(i), wudVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
