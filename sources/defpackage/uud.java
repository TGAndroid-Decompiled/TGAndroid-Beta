package defpackage;

import java.util.AbstractMap;
public final class uud extends xrd {
    public final yud h;

    public uud(yud yudVar) {
        super((byte) 1);
        this.h = yudVar;
    }

    @Override
    public final Object get(int i) {
        yud yudVar = this.h;
        clf.a(i, yudVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = yudVar.n;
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
