package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class pid extends zgd {
    public final tid r;

    public pid(tid tidVar) {
        super((byte) 2);
        this.r = tidVar;
    }

    @Override
    public final Object get(int i) {
        tid tidVar = this.r;
        yef.a(i, tidVar.w);
        Object[] objArr = tidVar.s;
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
