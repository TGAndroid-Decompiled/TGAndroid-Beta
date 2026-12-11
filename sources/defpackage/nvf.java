package defpackage;

import java.util.AbstractMap;
public final class nvf extends wsf {
    public final sid h;

    public nvf(sid sidVar) {
        super((byte) 3);
        this.h = sidVar;
    }

    @Override
    public final Object get(int i) {
        sid sidVar = this.h;
        fhf.a(i, sidVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = sidVar.n;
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
