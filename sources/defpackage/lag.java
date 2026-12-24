package defpackage;

import java.util.AbstractMap;
public final class lag extends v7g {
    public final ayd h;

    public lag(ayd aydVar) {
        super((byte) 3);
        this.h = aydVar;
    }

    @Override
    public final Object get(int i) {
        ayd aydVar = this.h;
        fxf.a(i, aydVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = aydVar.n;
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
