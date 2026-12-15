package defpackage;

import java.util.AbstractMap;
public final class ftd extends kpd {
    public final ktd h;

    public ftd(ktd ktdVar) {
        super((byte) 0);
        this.h = ktdVar;
    }

    @Override
    public final Object get(int i) {
        ktd ktdVar = this.h;
        lif.a(i, ktdVar.r ? 1 : 0);
        Object[] objArr = ktdVar.n;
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
