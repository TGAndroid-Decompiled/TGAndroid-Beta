package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class qvd extends btd {
    public final xvd c;

    public qvd(xvd xvdVar) {
        this.c = xvdVar;
    }

    @Override
    public final Object get(int i) {
        xvd xvdVar = this.c;
        jef.a(i, xvdVar.e);
        Object[] objArr = xvdVar.d;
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
