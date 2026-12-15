package defpackage;

import java.util.AbstractMap;
public final class vke extends bje {
    public final ble r;

    public vke(ble bleVar) {
        super((byte) 5);
        this.r = bleVar;
    }

    @Override
    public final Object get(int i) {
        ble bleVar = this.r;
        ehf.a(i, bleVar.x);
        Object[] objArr = bleVar.w;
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
