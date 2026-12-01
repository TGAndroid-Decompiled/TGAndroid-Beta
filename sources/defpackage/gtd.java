package defpackage;

import java.util.AbstractMap;
public final class gtd extends dsd {
    public final mtd r;

    public gtd(mtd mtdVar) {
        super((byte) 4);
        this.r = mtdVar;
    }

    @Override
    public final Object get(int i) {
        utd utdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(utdVar.c.x.get(i), utdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
