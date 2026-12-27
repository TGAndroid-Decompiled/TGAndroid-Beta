package defpackage;

import java.util.AbstractMap;
public final class csh extends yih {
    public final osh h;

    public csh(osh oshVar) {
        super((byte) 2);
        this.h = oshVar;
    }

    @Override
    public final Object get(int i) {
        osh oshVar = this.h;
        jeh.a(i, oshVar.r ? 1 : 0);
        Object[] objArr = oshVar.n;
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
