package defpackage;

import java.util.AbstractMap;
public final class brd extends gnd {
    public final hrd h;

    public brd(hrd hrdVar) {
        super((byte) 0);
        this.h = hrdVar;
    }

    @Override
    public final Object get(int i) {
        hrd hrdVar = this.h;
        dgf.a(i, hrdVar.r ? 1 : 0);
        Object[] objArr = hrdVar.n;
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
