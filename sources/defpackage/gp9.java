package defpackage;
public final class gp9 extends lz5 {
    public static final gp9 r = new gp9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient gp9 n;

    public gp9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = g06.o(i);
        } else {
            i2 = 0;
        }
        Object k = mp9.k(objArr, i, i2, 0);
        if (!(k instanceof Object[])) {
            this.d = k;
            Object k2 = mp9.k(objArr, i, i2, 1);
            if (!(k2 instanceof Object[])) {
                this.n = new gp9(k2, objArr, i, this);
                return;
            }
            throw ((xz5) ((Object[]) k2)[2]).a();
        }
        throw ((xz5) ((Object[]) k)[2]).a();
    }

    @Override
    public final g06 c() {
        boolean z = this.f;
        return new jp9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final g06 d() {
        boolean z = this.f;
        return new kp9(this, new lp9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object l = mp9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public gp9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public gp9(Object obj, Object[] objArr, int i, gp9 gp9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = gp9Var;
    }
}
