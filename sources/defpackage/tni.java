package defpackage;

import java.util.AbstractMap;
public final class tni extends dli {
    public final hbg h;

    public tni(hbg hbgVar) {
        super((byte) 3);
        this.h = hbgVar;
    }

    @Override
    public final Object get(int i) {
        hbg hbgVar = this.h;
        ici.a(i, hbgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hbgVar.n;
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
