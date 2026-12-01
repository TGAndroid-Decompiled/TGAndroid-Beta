package defpackage;

import java.util.AbstractMap;
public final class hsf extends rpf {
    public final ofd h;

    public hsf(ofd ofdVar) {
        super((byte) 3);
        this.h = ofdVar;
    }

    @Override
    public final Object get(int i) {
        ofd ofdVar = this.h;
        odf.a(i, ofdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ofdVar.n;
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
