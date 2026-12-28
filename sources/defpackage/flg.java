package defpackage;

import java.util.AbstractMap;
public final class flg extends dkg {
    public final llg r;

    public flg(llg llgVar) {
        super((byte) 4);
        this.r = llgVar;
    }

    @Override
    public final Object get(int i) {
        tlg tlgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(tlgVar.c.x.get(i), tlgVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
