package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class cod extends mmd {
    public final god r;

    public cod(god godVar) {
        super((byte) 2);
        this.r = godVar;
    }

    @Override
    public final Object get(int i) {
        god godVar = this.r;
        rlf.a(i, godVar.w);
        Object[] objArr = godVar.s;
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
