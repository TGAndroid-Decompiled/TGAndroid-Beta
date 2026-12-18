package defpackage;

import java.util.AbstractMap;
public final class b9e extends z7e {
    public final h9e r;

    public b9e(h9e h9eVar) {
        super((byte) 4);
        this.r = h9eVar;
    }

    @Override
    public final Object get(int i) {
        p9e p9eVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(p9eVar.c.x.get(i), p9eVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
