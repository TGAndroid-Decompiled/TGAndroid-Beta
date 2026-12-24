package defpackage;

import java.util.AbstractMap;
public final class f2e extends d1e {
    public final l2e r;

    public f2e(l2e l2eVar) {
        super((byte) 4);
        this.r = l2eVar;
    }

    @Override
    public final Object get(int i) {
        t2e t2eVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(t2eVar.c.x.get(i), t2eVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
