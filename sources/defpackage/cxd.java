package defpackage;

import java.util.AbstractMap;
public final class cxd extends gtd {
    public final hxd h;

    public cxd(hxd hxdVar) {
        super((byte) 0);
        this.h = hxdVar;
    }

    @Override
    public final Object get(int i) {
        hxd hxdVar = this.h;
        dmf.a(i, hxdVar.r ? 1 : 0);
        Object[] objArr = hxdVar.n;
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
