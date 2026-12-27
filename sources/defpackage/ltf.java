package defpackage;

import j$.util.Objects;
public final class ltf extends crf {
    public static final ltf e = new ltf(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public ltf(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override
    public final int g() {
        return this.d;
    }

    @Override
    public final Object get(int i) {
        bdh.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override
    public final int h() {
        return 0;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final Object[] m() {
        return this.c;
    }

    @Override
    public final int size() {
        return this.d;
    }
}
