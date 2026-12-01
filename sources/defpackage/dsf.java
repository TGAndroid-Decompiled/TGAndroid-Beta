package defpackage;

import java.util.AbstractMap;
public final class dsf extends npf {
    public final kfd h;

    public dsf(kfd kfdVar) {
        super((byte) 3);
        this.h = kfdVar;
    }

    @Override
    public final Object get(int i) {
        kfd kfdVar = this.h;
        kdf.a(i, kfdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = kfdVar.n;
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
