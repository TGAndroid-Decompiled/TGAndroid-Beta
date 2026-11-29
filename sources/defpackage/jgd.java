package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class jgd extends ted {
    public final ngd r;

    public jgd(ngd ngdVar) {
        super((byte) 2);
        this.r = ngdVar;
    }

    @Override
    public final Object get(int i) {
        ngd ngdVar = this.r;
        ocf.a(i, ngdVar.w);
        Object[] objArr = ngdVar.s;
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
