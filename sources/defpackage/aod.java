package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class aod extends kmd {
    public final eod r;

    public aod(eod eodVar) {
        super((byte) 2);
        this.r = eodVar;
    }

    @Override
    public final Object get(int i) {
        eod eodVar = this.r;
        plf.a(i, eodVar.w);
        Object[] objArr = eodVar.s;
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
