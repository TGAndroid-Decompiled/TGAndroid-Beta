package defpackage;

import java.util.AbstractMap;
public final class ryd extends tvd {
    public final wyd h;

    public ryd(wyd wydVar) {
        super((byte) 1);
        this.h = wydVar;
    }

    @Override
    public final Object get(int i) {
        wyd wydVar = this.h;
        nof.b(i, wydVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = wydVar.n;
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
