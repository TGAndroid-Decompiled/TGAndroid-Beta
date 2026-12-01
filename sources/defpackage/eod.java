package defpackage;

import java.util.AbstractMap;
public final class eod extends ikd {
    public final jod h;

    public eod(jod jodVar) {
        super((byte) 0);
        this.h = jodVar;
    }

    @Override
    public final Object get(int i) {
        jod jodVar = this.h;
        wcf.a(i, jodVar.r ? 1 : 0);
        Object[] objArr = jodVar.n;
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
