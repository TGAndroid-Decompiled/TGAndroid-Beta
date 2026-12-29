package defpackage;

import java.util.AbstractMap;
public final class dmi extends zci {
    public final pmi h;

    public dmi(pmi pmiVar) {
        super((byte) 2);
        this.h = pmiVar;
    }

    @Override
    public final Object get(int i) {
        pmi pmiVar = this.h;
        m9i.a(i, pmiVar.r ? 1 : 0);
        Object[] objArr = pmiVar.n;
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
