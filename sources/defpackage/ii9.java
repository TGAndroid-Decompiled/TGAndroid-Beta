package defpackage;
public final class ii9 extends pu5 {
    public static final ii9 r = new ii9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ii9 n;

    public ii9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = lv5.o(i);
        } else {
            i2 = 0;
        }
        Object h = oi9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = oi9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new ii9(h2, objArr, i, this);
                return;
            }
            throw ((cv5) ((Object[]) h2)[2]).a();
        }
        throw ((cv5) ((Object[]) h)[2]).a();
    }

    @Override
    public final li9 c() {
        boolean z = this.f;
        return new li9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final mi9 d() {
        boolean z = this.f;
        return new mi9(this, new ni9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = oi9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public ii9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ii9(Object obj, Object[] objArr, int i, ii9 ii9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ii9Var;
    }
}
