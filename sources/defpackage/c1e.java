package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class c1e extends mzd {
    public final g1e r;

    public c1e(g1e g1eVar) {
        super((byte) 2);
        this.r = g1eVar;
    }

    @Override
    public final Object get(int i) {
        g1e g1eVar = this.r;
        dzf.a(i, g1eVar.w);
        Object[] objArr = g1eVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.w;
    }
}
