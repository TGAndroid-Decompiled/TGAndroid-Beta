package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class bxd extends mud {
    public final ixd c;

    public bxd(ixd ixdVar) {
        this.c = ixdVar;
    }

    @Override
    public final Object get(int i) {
        ixd ixdVar = this.c;
        uff.a(i, ixdVar.e);
        Object[] objArr = ixdVar.d;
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
