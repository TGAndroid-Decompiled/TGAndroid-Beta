package defpackage;

import java.util.AbstractMap;
public final class evd extends hsd {
    public final ivd h;

    public evd(ivd ivdVar) {
        super((byte) 1);
        this.h = ivdVar;
    }

    @Override
    public final Object get(int i) {
        ivd ivdVar = this.h;
        mlf.a(i, ivdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ivdVar.n;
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
