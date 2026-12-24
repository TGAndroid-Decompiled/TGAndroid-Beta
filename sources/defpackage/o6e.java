package defpackage;

import java.util.AbstractMap;
public final class o6e extends u2e {
    public final t6e h;

    public o6e(t6e t6eVar) {
        super((byte) 0);
        this.h = t6eVar;
    }

    @Override
    public final Object get(int i) {
        t6e t6eVar = this.h;
        wwf.a(i, t6eVar.r ? 1 : 0);
        Object[] objArr = t6eVar.n;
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
