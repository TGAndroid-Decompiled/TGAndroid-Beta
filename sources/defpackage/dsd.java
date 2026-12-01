package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class dsd extends opd {
    public final ksd c;

    public dsd(ksd ksdVar) {
        this.c = ksdVar;
    }

    @Override
    public final Object get(int i) {
        ksd ksdVar = this.c;
        qaf.a(i, ksdVar.e);
        Object[] objArr = ksdVar.d;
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
