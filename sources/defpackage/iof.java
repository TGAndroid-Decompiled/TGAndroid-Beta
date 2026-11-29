package defpackage;

import java.util.AbstractMap;
public final class iof extends fff {
    public final uof h;

    public iof(uof uofVar) {
        super((byte) 2);
        this.h = uofVar;
    }

    @Override
    public final Object get(int i) {
        uof uofVar = this.h;
        s9f.a(i, uofVar.r ? 1 : 0);
        Object[] objArr = uofVar.n;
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
