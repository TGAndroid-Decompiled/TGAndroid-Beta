package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class sjd extends cid {
    public final wjd r;

    public sjd(wjd wjdVar) {
        super((byte) 2);
        this.r = wjdVar;
    }

    @Override
    public final Object get(int i) {
        wjd wjdVar = this.r;
        cgf.a(i, wjdVar.w);
        Object[] objArr = wjdVar.s;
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
