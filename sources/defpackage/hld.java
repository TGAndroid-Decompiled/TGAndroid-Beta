package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class hld extends qjd {
    public final lld r;

    public hld(lld lldVar) {
        super((byte) 2);
        this.r = lldVar;
    }

    @Override
    public final Object get(int i) {
        lld lldVar = this.r;
        rif.a(i, lldVar.w);
        Object[] objArr = lldVar.s;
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
