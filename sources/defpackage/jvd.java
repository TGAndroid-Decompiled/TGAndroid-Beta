package defpackage;

import j$.util.Objects;
public final class jvd extends esd {
    public final transient Object[] c;
    public final transient boolean d;
    public final transient int e;

    public jvd(int i, int i2, Object[] objArr) {
        this.c = objArr;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final Object get(int i) {
        jdf.a(i, this.e);
        Object obj = this.c[(i << 1) + (this.d ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.e;
    }
}
