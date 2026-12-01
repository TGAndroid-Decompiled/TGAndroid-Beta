package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class sid extends chd {
    public final wid r;

    public sid(wid widVar) {
        super((byte) 2);
        this.r = widVar;
    }

    @Override
    public final Object get(int i) {
        wid widVar = this.r;
        bff.a(i, widVar.w);
        Object[] objArr = widVar.s;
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
