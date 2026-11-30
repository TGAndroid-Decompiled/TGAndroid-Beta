package defpackage;

import java.util.AbstractMap;
public final class dnd extends ijd {
    public final ind h;

    public dnd(ind indVar) {
        super((byte) 0);
        this.h = indVar;
    }

    @Override
    public final Object get(int i) {
        ind indVar = this.h;
        vbf.a(i, indVar.r ? 1 : 0);
        Object[] objArr = indVar.n;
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
