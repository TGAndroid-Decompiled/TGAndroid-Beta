package defpackage;

import java.util.AbstractMap;
public final class gtf extends qqf {
    public final mgd h;

    public gtf(mgd mgdVar) {
        super((byte) 3);
        this.h = mgdVar;
    }

    @Override
    public final Object get(int i) {
        mgd mgdVar = this.h;
        nef.a(i, mgdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = mgdVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
