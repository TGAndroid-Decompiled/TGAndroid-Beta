package defpackage;

import java.util.AbstractMap;
public final class eye extends kwe {
    public final kye r;

    public eye(kye kyeVar) {
        super((byte) 5);
        this.r = kyeVar;
    }

    @Override
    public final Object get(int i) {
        kye kyeVar = this.r;
        xuf.a(i, kyeVar.x);
        Object[] objArr = kyeVar.w;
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
