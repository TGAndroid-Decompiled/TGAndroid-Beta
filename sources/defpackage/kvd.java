package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class kvd extends vsd {
    public final rvd c;

    public kvd(rvd rvdVar) {
        this.c = rvdVar;
    }

    @Override
    public final Object get(int i) {
        rvd rvdVar = this.c;
        bef.a(i, rvdVar.e);
        Object[] objArr = rvdVar.d;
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
