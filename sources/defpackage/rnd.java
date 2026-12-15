package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class rnd extends bmd {
    public final vnd r;

    public rnd(vnd vndVar) {
        super((byte) 2);
        this.r = vndVar;
    }

    @Override
    public final Object get(int i) {
        vnd vndVar = this.r;
        flf.a(i, vndVar.w);
        Object[] objArr = vndVar.s;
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
