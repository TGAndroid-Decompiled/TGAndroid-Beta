package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class mld extends wjd {
    public final qld r;

    public mld(qld qldVar) {
        super((byte) 2);
        this.r = qldVar;
    }

    @Override
    public final Object get(int i) {
        qld qldVar = this.r;
        xif.a(i, qldVar.w);
        Object[] objArr = qldVar.s;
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
