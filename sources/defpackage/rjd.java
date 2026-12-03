package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class rjd extends bid {
    public final vjd r;

    public rjd(vjd vjdVar) {
        super((byte) 2);
        this.r = vjdVar;
    }

    @Override
    public final Object get(int i) {
        vjd vjdVar = this.r;
        bgf.a(i, vjdVar.w);
        Object[] objArr = vjdVar.s;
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
