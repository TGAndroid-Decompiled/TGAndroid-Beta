package defpackage;

import java.util.AbstractMap;
public final class hle extends nje {
    public final nle r;

    public hle(nle nleVar) {
        super((byte) 5);
        this.r = nleVar;
    }

    @Override
    public final Object get(int i) {
        nle nleVar = this.r;
        qhf.a(i, nleVar.x);
        Object[] objArr = nleVar.w;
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
