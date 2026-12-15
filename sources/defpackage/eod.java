package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class eod extends omd {
    public final iod r;

    public eod(iod iodVar) {
        super((byte) 2);
        this.r = iodVar;
    }

    @Override
    public final Object get(int i) {
        iod iodVar = this.r;
        tlf.a(i, iodVar.w);
        Object[] objArr = iodVar.s;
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
