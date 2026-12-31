package defpackage;

import java.util.AbstractMap;
public final class mrg extends sng {
    public final rrg h;

    public mrg(rrg rrgVar) {
        super((byte) 0);
        this.h = rrgVar;
    }

    @Override
    public final Object get(int i) {
        rrg rrgVar = this.h;
        hli.a(i, rrgVar.r ? 1 : 0);
        Object[] objArr = rrgVar.n;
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
