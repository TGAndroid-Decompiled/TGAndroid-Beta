package defpackage;

import java.util.AbstractMap;
public final class euf extends blf {
    public final quf h;

    public euf(quf qufVar) {
        super((byte) 2);
        this.h = qufVar;
    }

    @Override
    public final Object get(int i) {
        quf qufVar = this.h;
        uff.a(i, qufVar.r ? 1 : 0);
        Object[] objArr = qufVar.n;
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
