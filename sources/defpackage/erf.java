package defpackage;

import java.util.AbstractMap;
public final class erf extends oof {
    public final ked h;

    public erf(ked kedVar) {
        super((byte) 3);
        this.h = kedVar;
    }

    @Override
    public final Object get(int i) {
        ked kedVar = this.h;
        icf.a(i, kedVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = kedVar.n;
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
