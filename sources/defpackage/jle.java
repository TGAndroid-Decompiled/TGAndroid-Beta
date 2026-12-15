package defpackage;

import java.util.AbstractMap;
public final class jle extends pje {
    public final ple r;

    public jle(ple pleVar) {
        super((byte) 5);
        this.r = pleVar;
    }

    @Override
    public final Object get(int i) {
        ple pleVar = this.r;
        shf.a(i, pleVar.x);
        Object[] objArr = pleVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}
