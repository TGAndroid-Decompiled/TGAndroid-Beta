package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class fmd extends pkd {
    public final jmd r;

    public fmd(jmd jmdVar) {
        super((byte) 2);
        this.r = jmdVar;
    }

    @Override
    public final Object get(int i) {
        jmd jmdVar = this.r;
        sjf.a(i, jmdVar.w);
        Object[] objArr = jmdVar.s;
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
