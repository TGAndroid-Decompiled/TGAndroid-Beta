package defpackage;

import java.util.AbstractMap;
public final class f5e extends l1e {
    public final k5e h;

    public f5e(k5e k5eVar) {
        super((byte) 0);
        this.h = k5eVar;
    }

    @Override
    public final Object get(int i) {
        k5e k5eVar = this.h;
        pvf.a(i, k5eVar.r ? 1 : 0);
        Object[] objArr = k5eVar.n;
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
