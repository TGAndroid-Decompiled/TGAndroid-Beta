package defpackage;

import java.util.AbstractMap;
public final class bde extends hbe {
    public final hde r;

    public bde(hde hdeVar) {
        super((byte) 5);
        this.r = hdeVar;
    }

    @Override
    public final Object get(int i) {
        hde hdeVar = this.r;
        f9f.a(i, hdeVar.x);
        Object[] objArr = hdeVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}
