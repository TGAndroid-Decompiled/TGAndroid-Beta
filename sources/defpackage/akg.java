package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class akg extends khg {
    public final hkg c;

    public akg(hkg hkgVar) {
        this.c = hkgVar;
    }

    @Override
    public final Object get(int i) {
        hkg hkgVar = this.c;
        t3i.a(i, hkgVar.e);
        Object[] objArr = hkgVar.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.e;
    }
}
