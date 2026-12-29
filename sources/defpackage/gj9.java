package defpackage;

import j$.util.Objects;
public final class gj9 extends fv5 {
    public static final gj9 e = new gj9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public gj9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override
    public final Object get(int i) {
        wyh.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override
    public final Object[] h() {
        return this.c;
    }

    @Override
    public final int k() {
        return this.d;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final int size() {
        return this.d;
    }
}
