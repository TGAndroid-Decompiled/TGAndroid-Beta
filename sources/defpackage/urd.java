package defpackage;

import java.util.AbstractMap;
public final class urd extends znd {
    public final zrd h;

    public urd(zrd zrdVar) {
        super((byte) 0);
        this.h = zrdVar;
    }

    @Override
    public final Object get(int i) {
        zrd zrdVar = this.h;
        ygf.a(i, zrdVar.r ? 1 : 0);
        Object[] objArr = zrdVar.n;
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
