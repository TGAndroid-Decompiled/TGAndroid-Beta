package defpackage;

import java.util.AbstractMap;
public final class soe extends yme {
    public final yoe r;

    public soe(yoe yoeVar) {
        super((byte) 5);
        this.r = yoeVar;
    }

    @Override
    public final Object get(int i) {
        yoe yoeVar = this.r;
        ykf.a(i, yoeVar.x);
        Object[] objArr = yoeVar.w;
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
