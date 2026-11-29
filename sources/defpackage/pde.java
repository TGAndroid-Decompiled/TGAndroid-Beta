package defpackage;

import java.util.AbstractMap;
public final class pde extends vbe {
    public final vde r;

    public pde(vde vdeVar) {
        super((byte) 5);
        this.r = vdeVar;
    }

    @Override
    public final Object get(int i) {
        vde vdeVar = this.r;
        r9f.a(i, vdeVar.x);
        Object[] objArr = vdeVar.w;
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
