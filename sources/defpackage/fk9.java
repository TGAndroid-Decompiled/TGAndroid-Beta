package defpackage;
public final class fk9 extends bv5 {
    public static final fk9 r = new fk9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient fk9 n;

    public fk9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = xv5.o(i);
        } else {
            i2 = 0;
        }
        Object h = lk9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = lk9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new fk9(h2, objArr, i, this);
                return;
            }
            throw ((ov5) ((Object[]) h2)[2]).a();
        }
        throw ((ov5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ik9 c() {
        boolean z = this.f;
        return new ik9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final jk9 d() {
        boolean z = this.f;
        return new jk9(this, new kk9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = lk9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public fk9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public fk9(Object obj, Object[] objArr, int i, fk9 fk9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = fk9Var;
    }
}
