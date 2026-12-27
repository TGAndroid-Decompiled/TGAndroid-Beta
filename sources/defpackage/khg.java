package defpackage;

import java.util.AbstractMap;
public final class khg extends qfg {
    public final qhg r;

    public khg(qhg qhgVar) {
        super((byte) 5);
        this.r = qhgVar;
    }

    @Override
    public final Object get(int i) {
        qhg qhgVar = this.r;
        ieh.a(i, qhgVar.x);
        Object[] objArr = qhgVar.w;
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
