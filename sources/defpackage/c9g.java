package defpackage;

import java.util.AbstractMap;
public final class c9g extends m6g {
    public final rwd h;

    public c9g(rwd rwdVar) {
        super((byte) 3);
        this.h = rwdVar;
    }

    @Override
    public final Object get(int i) {
        rwd rwdVar = this.h;
        yvf.a(i, rwdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = rwdVar.n;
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
