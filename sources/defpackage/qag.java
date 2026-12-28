package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class qag extends a9g {
    public final uag r;

    public qag(uag uagVar) {
        super((byte) 2);
        this.r = uagVar;
    }

    @Override
    public final Object get(int i) {
        uag uagVar = this.r;
        v9i.a(i, uagVar.w);
        Object[] objArr = uagVar.s;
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
