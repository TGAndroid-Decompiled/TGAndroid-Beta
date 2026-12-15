package defpackage;

import java.util.AbstractMap;
public final class pxf extends zuf {
    public final vkd h;

    public pxf(vkd vkdVar) {
        super((byte) 3);
        this.h = vkdVar;
    }

    @Override
    public final Object get(int i) {
        vkd vkdVar = this.h;
        jjf.a(i, vkdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = vkdVar.n;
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
