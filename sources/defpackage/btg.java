package defpackage;

import java.util.AbstractMap;
public final class btg extends dqg {
    public final gtg h;

    public btg(gtg gtgVar) {
        super((byte) 1);
        this.h = gtgVar;
    }

    @Override
    public final Object get(int i) {
        gtg gtgVar = this.h;
        hmi.a(i, gtgVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = gtgVar.n;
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
