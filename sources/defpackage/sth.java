package defpackage;

import java.util.AbstractMap;
public final class sth extends crh {
    public final hhf h;

    public sth(hhf hhfVar) {
        super((byte) 3);
        this.h = hhfVar;
    }

    @Override
    public final Object get(int i) {
        hhf hhfVar = this.h;
        qhh.a(i, hhfVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = hhfVar.n;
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
