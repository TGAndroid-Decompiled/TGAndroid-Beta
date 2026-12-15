package defpackage;

import java.util.AbstractMap;
public final class rtd extends wpd {
    public final wtd h;

    public rtd(wtd wtdVar) {
        super((byte) 0);
        this.h = wtdVar;
    }

    @Override
    public final Object get(int i) {
        wtd wtdVar = this.h;
        xif.a(i, wtdVar.r ? 1 : 0);
        Object[] objArr = wtdVar.n;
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
