package defpackage;

import java.util.AbstractMap;
public final class rsd extends tpd {
    public final vsd h;

    public rsd(vsd vsdVar) {
        super((byte) 1);
        this.h = vsdVar;
    }

    @Override
    public final Object get(int i) {
        vsd vsdVar = this.h;
        oif.b(i, vsdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = vsdVar.n;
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
