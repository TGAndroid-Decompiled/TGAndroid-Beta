package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class jvg extends tsg {
    public final qvg c;

    public jvg(qvg qvgVar) {
        this.c = qvgVar;
    }

    @Override
    public final Object get(int i) {
        qvg qvgVar = this.c;
        bgi.a(i, qvgVar.e);
        Object[] objArr = qvgVar.d;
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
