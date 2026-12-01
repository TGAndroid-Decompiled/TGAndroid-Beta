package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class esd extends ppd {
    public final lsd c;

    public esd(lsd lsdVar) {
        this.c = lsdVar;
    }

    @Override
    public final Object get(int i) {
        lsd lsdVar = this.c;
        raf.a(i, lsdVar.e);
        Object[] objArr = lsdVar.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.e;
    }
}
