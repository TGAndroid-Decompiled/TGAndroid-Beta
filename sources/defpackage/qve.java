package defpackage;

import java.util.AbstractMap;
public final class qve extends vte {
    public final wve r;

    public qve(wve wveVar) {
        super((byte) 5);
        this.r = wveVar;
    }

    @Override
    public final Object get(int i) {
        wve wveVar = this.r;
        ksf.a(i, wveVar.x);
        Object[] objArr = wveVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}
