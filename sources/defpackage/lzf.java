package defpackage;

import java.util.AbstractMap;
public final class lzf extends hqf {
    public final xzf h;

    public lzf(xzf xzfVar) {
        super((byte) 2);
        this.h = xzfVar;
    }

    @Override
    public final Object get(int i) {
        xzf xzfVar = this.h;
        zkf.a(i, xzfVar.r ? 1 : 0);
        Object[] objArr = xzfVar.n;
        int i2 = i << 1;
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
