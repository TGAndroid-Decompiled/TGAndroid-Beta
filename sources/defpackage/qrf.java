package defpackage;

import java.util.AbstractMap;
public final class qrf extends nif {
    public final csf h;

    public qrf(csf csfVar) {
        super((byte) 2);
        this.h = csfVar;
    }

    @Override
    public final Object get(int i) {
        csf csfVar = this.h;
        ddf.a(i, csfVar.r ? 1 : 0);
        Object[] objArr = csfVar.n;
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
