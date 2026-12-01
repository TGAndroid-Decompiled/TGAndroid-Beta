package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class tid extends dhd {
    public final xid r;

    public tid(xid xidVar) {
        super((byte) 2);
        this.r = xidVar;
    }

    @Override
    public final Object get(int i) {
        xid xidVar = this.r;
        cff.a(i, xidVar.w);
        Object[] objArr = xidVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.w;
    }
}
