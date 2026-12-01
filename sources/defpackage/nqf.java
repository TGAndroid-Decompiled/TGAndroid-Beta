package defpackage;

import java.util.AbstractMap;
public final class nqf extends khf {
    public final zqf h;

    public nqf(zqf zqfVar) {
        super((byte) 2);
        this.h = zqfVar;
    }

    @Override
    public final Object get(int i) {
        zqf zqfVar = this.h;
        acf.a(i, zqfVar.r ? 1 : 0);
        Object[] objArr = zqfVar.n;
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
