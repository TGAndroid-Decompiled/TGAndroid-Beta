package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class stf extends crf {
    public final ztf c;

    public stf(ztf ztfVar) {
        this.c = ztfVar;
    }

    @Override
    public final Object get(int i) {
        ztf ztfVar = this.c;
        bdh.a(i, ztfVar.e);
        Object[] objArr = ztfVar.d;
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
