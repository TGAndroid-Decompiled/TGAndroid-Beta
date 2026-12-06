package defpackage;
public final class hg9 extends os5 {
    public static final hg9 r = new hg9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient hg9 n;

    public hg9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = kt5.o(i);
        } else {
            i2 = 0;
        }
        Object h = ng9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = ng9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new hg9(h2, objArr, i, this);
                return;
            }
            throw ((bt5) ((Object[]) h2)[2]).a();
        }
        throw ((bt5) ((Object[]) h)[2]).a();
    }

    @Override
    public final kg9 c() {
        boolean z = this.f;
        return new kg9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final lg9 d() {
        boolean z = this.f;
        return new lg9(this, new mg9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = ng9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public hg9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public hg9(Object obj, Object[] objArr, int i, hg9 hg9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = hg9Var;
    }
}
