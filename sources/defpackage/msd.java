package defpackage;

import java.util.AbstractMap;
public final class msd extends opd {
    public final qsd h;

    public msd(qsd qsdVar) {
        super((byte) 1);
        this.h = qsdVar;
    }

    @Override
    public final Object get(int i) {
        qsd qsdVar = this.h;
        iif.b(i, qsdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = qsdVar.n;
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
