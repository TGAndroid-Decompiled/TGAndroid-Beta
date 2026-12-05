package defpackage;

import java.util.AbstractMap;
public final class mie extends sge {
    public final sie r;

    public mie(sie sieVar) {
        super((byte) 5);
        this.r = sieVar;
    }

    @Override
    public final Object get(int i) {
        sie sieVar = this.r;
        tef.a(i, sieVar.x);
        Object[] objArr = sieVar.w;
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
