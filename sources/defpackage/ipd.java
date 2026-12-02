package defpackage;

import java.util.AbstractMap;
public final class ipd extends mld {
    public final npd h;

    public ipd(npd npdVar) {
        super((byte) 0);
        this.h = npdVar;
    }

    @Override
    public final Object get(int i) {
        npd npdVar = this.h;
        aef.a(i, npdVar.r ? 1 : 0);
        Object[] objArr = npdVar.n;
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
