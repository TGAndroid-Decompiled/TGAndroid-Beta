package defpackage;

import java.util.AbstractMap;
public final class owg extends mvg {
    public final uwg r;

    public owg(uwg uwgVar) {
        super((byte) 4);
        this.r = uwgVar;
    }

    @Override
    public final Object get(int i) {
        bxg bxgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(bxgVar.c.x.get(i), bxgVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
