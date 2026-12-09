package defpackage;

import java.util.AbstractMap;
public final class jtd extends mqd {
    public final ntd h;

    public jtd(ntd ntdVar) {
        super((byte) 1);
        this.h = ntdVar;
    }

    @Override
    public final Object get(int i) {
        ntd ntdVar = this.h;
        qjf.a(i, ntdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ntdVar.n;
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
