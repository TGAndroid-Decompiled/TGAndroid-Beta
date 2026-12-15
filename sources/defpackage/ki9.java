package defpackage;
public final class ki9 extends ru5 {
    public static final ki9 r = new ki9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ki9 n;

    public ki9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = nv5.o(i);
        } else {
            i2 = 0;
        }
        Object h = qi9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = qi9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new ki9(h2, objArr, i, this);
                return;
            }
            throw ((ev5) ((Object[]) h2)[2]).a();
        }
        throw ((ev5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ni9 c() {
        boolean z = this.f;
        return new ni9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final oi9 d() {
        boolean z = this.f;
        return new oi9(this, new pi9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = qi9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public ki9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ki9(Object obj, Object[] objArr, int i, ki9 ki9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ki9Var;
    }
}
