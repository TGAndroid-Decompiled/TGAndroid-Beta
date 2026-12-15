package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class nxd extends yud {
    public final uxd c;

    public nxd(uxd uxdVar) {
        this.c = uxdVar;
    }

    @Override
    public final Object get(int i) {
        uxd uxdVar = this.c;
        ggf.a(i, uxdVar.e);
        Object[] objArr = uxdVar.d;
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
