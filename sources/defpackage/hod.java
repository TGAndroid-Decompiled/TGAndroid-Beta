package defpackage;

import java.util.AbstractMap;
public final class hod extends lkd {
    public final mod h;

    public hod(mod modVar) {
        super((byte) 0);
        this.h = modVar;
    }

    @Override
    public final Object get(int i) {
        mod modVar = this.h;
        zcf.a(i, modVar.r ? 1 : 0);
        Object[] objArr = modVar.n;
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
