package defpackage;

import java.util.AbstractMap;
public final class txf extends dvf {
    public final zkd h;

    public txf(zkd zkdVar) {
        super((byte) 3);
        this.h = zkdVar;
    }

    @Override
    public final Object get(int i) {
        zkd zkdVar = this.h;
        njf.a(i, zkdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = zkdVar.n;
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
