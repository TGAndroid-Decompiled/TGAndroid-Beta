package defpackage;

import java.util.AbstractMap;
public final class ord extends snd {
    public final trd h;

    public ord(trd trdVar) {
        super((byte) 0);
        this.h = trdVar;
    }

    @Override
    public final Object get(int i) {
        trd trdVar = this.h;
        qgf.a(i, trdVar.r ? 1 : 0);
        Object[] objArr = trdVar.n;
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
