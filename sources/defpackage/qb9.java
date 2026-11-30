package defpackage;
public final class qb9 extends ep5 {
    public static final qb9 r = new qb9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient qb9 n;

    public qb9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = aq5.o(i);
        } else {
            i2 = 0;
        }
        Object h = wb9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = wb9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new qb9(h2, objArr, i, this);
                return;
            }
            throw ((rp5) ((Object[]) h2)[2]).a();
        }
        throw ((rp5) ((Object[]) h)[2]).a();
    }

    @Override
    public final tb9 c() {
        boolean z = this.f;
        return new tb9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ub9 d() {
        boolean z = this.f;
        return new ub9(this, new vb9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = wb9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public qb9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public qb9(Object obj, Object[] objArr, int i, qb9 qb9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = qb9Var;
    }
}
