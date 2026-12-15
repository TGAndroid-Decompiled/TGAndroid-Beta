package defpackage;

import java.util.AbstractMap;
public final class gvd extends jsd {
    public final kvd h;

    public gvd(kvd kvdVar) {
        super((byte) 1);
        this.h = kvdVar;
    }

    @Override
    public final Object get(int i) {
        kvd kvdVar = this.h;
        olf.a(i, kvdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = kvdVar.n;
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
