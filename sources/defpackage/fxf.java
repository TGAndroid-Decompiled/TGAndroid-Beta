package defpackage;

import java.util.AbstractMap;
public final class fxf extends puf {
    public final mkd h;

    public fxf(mkd mkdVar) {
        super((byte) 3);
        this.h = mkdVar;
    }

    @Override
    public final Object get(int i) {
        mkd mkdVar = this.h;
        zif.a(i, mkdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = mkdVar.n;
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
