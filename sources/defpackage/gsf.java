package defpackage;

import java.util.AbstractMap;
public final class gsf extends qpf {
    public final nfd h;

    public gsf(nfd nfdVar) {
        super((byte) 3);
        this.h = nfdVar;
    }

    @Override
    public final Object get(int i) {
        nfd nfdVar = this.h;
        ndf.a(i, nfdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = nfdVar.n;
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
