package defpackage;
public final class ch9 extends rt5 {
    public static final ch9 r = new ch9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ch9 n;

    public ch9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = nu5.o(i);
        } else {
            i2 = 0;
        }
        Object h = ih9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = ih9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new ch9(h2, objArr, i, this);
                return;
            }
            throw ((eu5) ((Object[]) h2)[2]).a();
        }
        throw ((eu5) ((Object[]) h)[2]).a();
    }

    @Override
    public final fh9 c() {
        boolean z = this.f;
        return new fh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final gh9 d() {
        boolean z = this.f;
        return new gh9(this, new hh9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = ih9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public ch9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ch9(Object obj, Object[] objArr, int i, ch9 ch9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ch9Var;
    }
}
