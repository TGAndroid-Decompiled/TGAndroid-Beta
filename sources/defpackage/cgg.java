package defpackage;

import java.util.AbstractMap;
public final class cgg extends jcg {
    public final hgg h;

    public cgg(hgg hggVar) {
        super((byte) 0);
        this.h = hggVar;
    }

    @Override
    public final Object get(int i) {
        hgg hggVar = this.h;
        l8i.a(i, hggVar.r ? 1 : 0);
        Object[] objArr = hggVar.n;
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
