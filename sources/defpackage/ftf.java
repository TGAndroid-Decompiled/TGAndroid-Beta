package defpackage;

import java.util.AbstractMap;
public final class ftf extends ckf {
    public final rtf h;

    public ftf(rtf rtfVar) {
        super((byte) 2);
        this.h = rtfVar;
    }

    @Override
    public final Object get(int i) {
        rtf rtfVar = this.h;
        uef.a(i, rtfVar.r ? 1 : 0);
        Object[] objArr = rtfVar.n;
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
