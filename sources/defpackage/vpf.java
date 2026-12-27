package defpackage;

import java.util.AbstractMap;
public final class vpf extends bmf {
    public final aqf h;

    public vpf(aqf aqfVar) {
        super((byte) 0);
        this.h = aqfVar;
    }

    @Override
    public final Object get(int i) {
        aqf aqfVar = this.h;
        lgh.a(i, aqfVar.r ? 1 : 0);
        Object[] objArr = aqfVar.n;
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
