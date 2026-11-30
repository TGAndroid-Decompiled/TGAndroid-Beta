package defpackage;

import java.util.AbstractMap;
public final class lld extends qhd {
    public final qld h;

    public lld(qld qldVar) {
        super((byte) 0);
        this.h = qldVar;
    }

    @Override
    public final Object get(int i) {
        qld qldVar = this.h;
        caf.a(i, qldVar.r ? 1 : 0);
        Object[] objArr = qldVar.n;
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
