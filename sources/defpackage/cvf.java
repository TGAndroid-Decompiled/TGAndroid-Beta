package defpackage;

import java.util.AbstractMap;
public final class cvf extends lsf {
    public final hid h;

    public cvf(hid hidVar) {
        super((byte) 3);
        this.h = hidVar;
    }

    @Override
    public final Object get(int i) {
        hid hidVar = this.h;
        ngf.a(i, hidVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hidVar.n;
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
