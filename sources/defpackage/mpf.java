package defpackage;

import java.util.AbstractMap;
public final class mpf extends wmf {
    public final scd h;

    public mpf(scd scdVar) {
        super((byte) 3);
        this.h = scdVar;
    }

    @Override
    public final Object get(int i) {
        scd scdVar = this.h;
        oaf.a(i, scdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = scdVar.n;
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
