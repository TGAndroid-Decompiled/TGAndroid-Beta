package defpackage;

import java.util.AbstractMap;
public final class jud extends htd {
    public final pud r;

    public jud(pud pudVar) {
        super((byte) 4);
        this.r = pudVar;
    }

    @Override
    public final Object get(int i) {
        xud xudVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(xudVar.c.x.get(i), xudVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
