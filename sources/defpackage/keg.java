package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class keg extends ucg {
    public final oeg r;

    public keg(oeg oegVar) {
        super((byte) 2);
        this.r = oegVar;
    }

    @Override
    public final Object get(int i) {
        oeg oegVar = this.r;
        ndi.a(i, oegVar.w);
        Object[] objArr = oegVar.s;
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
