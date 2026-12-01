package defpackage;
public final class be9 extends fr5 {
    public static final be9 r = new be9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient be9 n;

    public be9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = bs5.o(i);
        } else {
            i2 = 0;
        }
        Object h = he9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = he9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new be9(h2, objArr, i, this);
                return;
            }
            throw ((sr5) ((Object[]) h2)[2]).a();
        }
        throw ((sr5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ee9 c() {
        boolean z = this.f;
        return new ee9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final fe9 d() {
        boolean z = this.f;
        return new fe9(this, new ge9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = he9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public be9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public be9(Object obj, Object[] objArr, int i, be9 be9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = be9Var;
    }
}
