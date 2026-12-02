package defpackage;

import java.util.AbstractMap;
public final class rrf extends oif {
    public final dsf h;

    public rrf(dsf dsfVar) {
        super((byte) 2);
        this.h = dsfVar;
    }

    @Override
    public final Object get(int i) {
        dsf dsfVar = this.h;
        edf.a(i, dsfVar.r ? 1 : 0);
        Object[] objArr = dsfVar.n;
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
