package defpackage;

import java.util.AbstractMap;
public final class iod extends mkd {
    public final nod h;

    public iod(nod nodVar) {
        super((byte) 0);
        this.h = nodVar;
    }

    @Override
    public final Object get(int i) {
        nod nodVar = this.h;
        adf.a(i, nodVar.r ? 1 : 0);
        Object[] objArr = nodVar.n;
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
