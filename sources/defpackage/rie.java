package defpackage;

import java.util.AbstractMap;
public final class rie extends xge {
    public final xie r;

    public rie(xie xieVar) {
        super((byte) 5);
        this.r = xieVar;
    }

    @Override
    public final Object get(int i) {
        xie xieVar = this.r;
        zef.a(i, xieVar.x);
        Object[] objArr = xieVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}
