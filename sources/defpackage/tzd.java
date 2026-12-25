package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class tzd extends dyd {
    public final xzd r;

    public tzd(xzd xzdVar) {
        super((byte) 2);
        this.r = xzdVar;
    }

    @Override
    public final Object get(int i) {
        xzd xzdVar = this.r;
        wxf.a(i, xzdVar.w);
        Object[] objArr = xzdVar.s;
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
