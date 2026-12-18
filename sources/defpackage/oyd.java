package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class oyd extends ywd {
    public final syd r;

    public oyd(syd sydVar) {
        super((byte) 2);
        this.r = sydVar;
    }

    @Override
    public final Object get(int i) {
        syd sydVar = this.r;
        qwf.a(i, sydVar.w);
        Object[] objArr = sydVar.s;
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
