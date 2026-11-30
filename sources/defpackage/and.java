package defpackage;

import java.util.AbstractMap;
public final class and extends dkd {
    public final fnd h;

    public and(fnd fndVar) {
        super((byte) 1);
        this.h = fndVar;
    }

    @Override
    public final Object get(int i) {
        fnd fndVar = this.h;
        acf.a(i, fndVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = fndVar.n;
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
