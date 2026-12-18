package defpackage;

import java.util.AbstractMap;
public final class j6g extends fxf {
    public final v6g h;

    public j6g(v6g v6gVar) {
        super((byte) 2);
        this.h = v6gVar;
    }

    @Override
    public final Object get(int i) {
        v6g v6gVar = this.h;
        lsf.a(i, v6gVar.r ? 1 : 0);
        Object[] objArr = v6gVar.n;
        int i2 = i << 1;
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
