package defpackage;

import java.util.AbstractMap;
public final class pvf extends lmf {
    public final bwf h;

    public pvf(bwf bwfVar) {
        super((byte) 2);
        this.h = bwfVar;
    }

    @Override
    public final Object get(int i) {
        bwf bwfVar = this.h;
        fhf.a(i, bwfVar.r ? 1 : 0);
        Object[] objArr = bwfVar.n;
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
