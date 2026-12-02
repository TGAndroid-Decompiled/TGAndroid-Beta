package defpackage;

import java.util.AbstractMap;
public final class htf extends rqf {
    public final ngd h;

    public htf(ngd ngdVar) {
        super((byte) 3);
        this.h = ngdVar;
    }

    @Override
    public final Object get(int i) {
        ngd ngdVar = this.h;
        oef.a(i, ngdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ngdVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
