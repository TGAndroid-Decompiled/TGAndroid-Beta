package defpackage;

import java.util.AbstractMap;
public final class kje extends qhe {
    public final qje r;

    public kje(qje qjeVar) {
        super((byte) 5);
        this.r = qjeVar;
    }

    @Override
    public final Object get(int i) {
        qje qjeVar = this.r;
        tff.a(i, qjeVar.x);
        Object[] objArr = qjeVar.w;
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
