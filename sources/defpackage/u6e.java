package defpackage;

import java.util.AbstractMap;
public final class u6e extends v3e {
    public final z6e h;

    public u6e(z6e z6eVar) {
        super((byte) 1);
        this.h = z6eVar;
    }

    @Override
    public final Object get(int i) {
        z6e z6eVar = this.h;
        uxf.a(i, z6eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = z6eVar.n;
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
