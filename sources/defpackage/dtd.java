package defpackage;

import java.util.AbstractMap;
public final class dtd extends fqd {
    public final htd h;

    public dtd(htd htdVar) {
        super((byte) 1);
        this.h = htdVar;
    }

    @Override
    public final Object get(int i) {
        htd htdVar = this.h;
        ijf.a(i, htdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = htdVar.n;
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
