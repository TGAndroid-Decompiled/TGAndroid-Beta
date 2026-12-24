package defpackage;

import j$.util.Objects;
public final class isd extends hsd {
    public static final isd s = new isd(new Object[0]);
    public final transient Object[] r;

    public isd(Object[] objArr) {
        super((byte) 0);
        this.r = objArr;
    }

    @Override
    public final int c(Object[] objArr) {
        System.arraycopy(this.r, 0, objArr, 0, 0);
        return 0;
    }

    @Override
    public final Object get(int i) {
        gsf.a(i, 0);
        Object obj = this.r[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override
    public final Object[] k() {
        return this.r;
    }

    @Override
    public final int size() {
        return 0;
    }
}
