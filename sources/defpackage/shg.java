package defpackage;

import java.util.AbstractMap;
public final class shg extends teg {
    public final xhg h;

    public shg(xhg xhgVar) {
        super((byte) 1);
        this.h = xhgVar;
    }

    @Override
    public final Object get(int i) {
        xhg xhgVar = this.h;
        u9i.a(i, xhgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = xhgVar.n;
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
