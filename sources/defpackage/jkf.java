package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class jkf extends tif {
    public final nkf r;

    public jkf(nkf nkfVar) {
        super((byte) 2);
        this.r = nkfVar;
    }

    @Override
    public final Object get(int i) {
        nkf nkfVar = this.r;
        pih.a(i, nkfVar.w);
        Object[] objArr = nkfVar.s;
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
