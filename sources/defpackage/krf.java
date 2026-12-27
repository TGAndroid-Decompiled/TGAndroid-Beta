package defpackage;

import java.util.AbstractMap;
public final class krf extends lof {
    public final prf h;

    public krf(prf prfVar) {
        super((byte) 1);
        this.h = prfVar;
    }

    @Override
    public final Object get(int i) {
        prf prfVar = this.h;
        nih.a(i, prfVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = prfVar.n;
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
