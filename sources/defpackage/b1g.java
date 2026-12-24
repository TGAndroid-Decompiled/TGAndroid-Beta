package defpackage;

import java.util.AbstractMap;
public final class b1g extends lyf {
    public final hod h;

    public b1g(hod hodVar) {
        super((byte) 3);
        this.h = hodVar;
    }

    @Override
    public final Object get(int i) {
        hod hodVar = this.h;
        nmf.a(i, hodVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hodVar.n;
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
