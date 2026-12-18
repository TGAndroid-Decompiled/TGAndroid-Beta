package defpackage;

import java.util.AbstractMap;
public final class o5e extends q2e {
    public final t5e h;

    public o5e(t5e t5eVar) {
        super((byte) 1);
        this.h = t5eVar;
    }

    @Override
    public final Object get(int i) {
        t5e t5eVar = this.h;
        pwf.a(i, t5eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = t5eVar.n;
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
