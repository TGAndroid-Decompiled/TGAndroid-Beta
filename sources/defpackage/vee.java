package defpackage;

import java.util.AbstractMap;
public final class vee extends bde {
    public final bfe r;

    public vee(bfe bfeVar) {
        super((byte) 5);
        this.r = bfeVar;
    }

    @Override
    public final Object get(int i) {
        bfe bfeVar = this.r;
        yaf.a(i, bfeVar.x);
        Object[] objArr = bfeVar.w;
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
