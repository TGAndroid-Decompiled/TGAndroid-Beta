package defpackage;
public final class lh9 extends st5 {
    public static final lh9 r = new lh9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient lh9 n;

    public lh9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = ou5.o(i);
        } else {
            i2 = 0;
        }
        Object h = rh9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = rh9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new lh9(h2, objArr, i, this);
                return;
            }
            throw ((fu5) ((Object[]) h2)[2]).a();
        }
        throw ((fu5) ((Object[]) h)[2]).a();
    }

    @Override
    public final oh9 c() {
        boolean z = this.f;
        return new oh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ph9 d() {
        boolean z = this.f;
        return new ph9(this, new qh9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = rh9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public lh9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public lh9(Object obj, Object[] objArr, int i, lh9 lh9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = lh9Var;
    }
}
