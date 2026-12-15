package defpackage;

import java.util.AbstractMap;
public final class fle extends lje {
    public final lle r;

    public fle(lle lleVar) {
        super((byte) 5);
        this.r = lleVar;
    }

    @Override
    public final Object get(int i) {
        lle lleVar = this.r;
        ohf.a(i, lleVar.x);
        Object[] objArr = lleVar.w;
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
