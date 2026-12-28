package defpackage;

import java.util.AbstractMap;
public final class jii extends g9i {
    public final vii h;

    public jii(vii viiVar) {
        super((byte) 2);
        this.h = viiVar;
    }

    @Override
    public final Object get(int i) {
        vii viiVar = this.h;
        v5i.a(i, viiVar.r ? 1 : 0);
        Object[] objArr = viiVar.n;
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
