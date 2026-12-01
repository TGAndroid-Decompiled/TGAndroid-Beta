package defpackage;

import java.util.AbstractMap;
public final class qqf extends nhf {
    public final crf h;

    public qqf(crf crfVar) {
        super((byte) 2);
        this.h = crfVar;
    }

    @Override
    public final Object get(int i) {
        crf crfVar = this.h;
        dcf.a(i, crfVar.r ? 1 : 0);
        Object[] objArr = crfVar.n;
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
