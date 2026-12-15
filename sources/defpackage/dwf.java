package defpackage;

import java.util.AbstractMap;
public final class dwf extends zmf {
    public final pwf h;

    public dwf(pwf pwfVar) {
        super((byte) 2);
        this.h = pwfVar;
    }

    @Override
    public final Object get(int i) {
        pwf pwfVar = this.h;
        thf.a(i, pwfVar.r ? 1 : 0);
        Object[] objArr = pwfVar.n;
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
