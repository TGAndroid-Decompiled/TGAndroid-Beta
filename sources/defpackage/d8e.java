package defpackage;

import java.util.AbstractMap;
public final class d8e extends e5e {
    public final i8e h;

    public d8e(i8e i8eVar) {
        super((byte) 1);
        this.h = i8eVar;
    }

    @Override
    public final Object get(int i) {
        i8e i8eVar = this.h;
        czf.a(i, i8eVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = i8eVar.n;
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
