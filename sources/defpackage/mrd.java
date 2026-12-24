package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class mrd extends wpd {
    public final qrd r;

    public mrd(qrd qrdVar) {
        super((byte) 2);
        this.r = qrdVar;
    }

    @Override
    public final Object get(int i) {
        qrd qrdVar = this.r;
        xof.a(i, qrdVar.w);
        Object[] objArr = qrdVar.s;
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
