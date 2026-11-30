package defpackage;

import java.util.AbstractMap;
public final class sod extends vld {
    public final xod h;

    public sod(xod xodVar) {
        super((byte) 1);
        this.h = xodVar;
    }

    @Override
    public final Object get(int i) {
        xod xodVar = this.h;
        udf.a(i, xodVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = xodVar.n;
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
