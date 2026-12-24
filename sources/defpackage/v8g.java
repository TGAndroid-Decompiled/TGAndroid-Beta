package defpackage;

import java.util.AbstractMap;
public final class v8g extends szf {
    public final h9g h;

    public v8g(h9g h9gVar) {
        super((byte) 2);
        this.h = h9gVar;
    }

    @Override
    public final Object get(int i) {
        h9g h9gVar = this.h;
        yuf.a(i, h9gVar.r ? 1 : 0);
        Object[] objArr = h9gVar.n;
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
