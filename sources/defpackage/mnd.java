package defpackage;

import java.util.AbstractMap;
public final class mnd extends pkd {
    public final rnd h;

    public mnd(rnd rndVar) {
        super((byte) 1);
        this.h = rndVar;
    }

    @Override
    public final Object get(int i) {
        rnd rndVar = this.h;
        mcf.a(i, rndVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = rndVar.n;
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
