package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class lxd extends wud {
    public final sxd c;

    public lxd(sxd sxdVar) {
        this.c = sxdVar;
    }

    @Override
    public final Object get(int i) {
        sxd sxdVar = this.c;
        egf.a(i, sxdVar.e);
        Object[] objArr = sxdVar.d;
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
