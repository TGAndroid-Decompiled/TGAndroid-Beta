package defpackage;

import java.util.AbstractMap;
public final class bwf extends xmf {
    public final nwf h;

    public bwf(nwf nwfVar) {
        super((byte) 2);
        this.h = nwfVar;
    }

    @Override
    public final Object get(int i) {
        nwf nwfVar = this.h;
        rhf.a(i, nwfVar.r ? 1 : 0);
        Object[] objArr = nwfVar.n;
        int i2 = i << 1;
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
