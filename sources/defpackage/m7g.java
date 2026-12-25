package defpackage;

import java.util.AbstractMap;
public final class m7g extends jyf {
    public final y7g h;

    public m7g(y7g y7gVar) {
        super((byte) 2);
        this.h = y7gVar;
    }

    @Override
    public final Object get(int i) {
        y7g y7gVar = this.h;
        qtf.a(i, y7gVar.r ? 1 : 0);
        Object[] objArr = y7gVar.n;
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
