package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class phd extends zfd {
    public final thd r;

    public phd(thd thdVar) {
        super((byte) 2);
        this.r = thdVar;
    }

    @Override
    public final Object get(int i) {
        thd thdVar = this.r;
        xdf.a(i, thdVar.w);
        Object[] objArr = thdVar.s;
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
