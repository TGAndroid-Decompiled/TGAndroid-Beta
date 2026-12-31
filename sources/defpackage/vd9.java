package defpackage;
public final class vd9 extends nr5 {
    public static final vd9 r = new vd9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient vd9 n;

    public vd9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = hs5.o(i);
        } else {
            i2 = 0;
        }
        Object k = be9.k(objArr, i, i2, 0);
        if (!(k instanceof Object[])) {
            this.d = k;
            Object k2 = be9.k(objArr, i, i2, 1);
            if (!(k2 instanceof Object[])) {
                this.n = new vd9(k2, objArr, i, this);
                return;
            }
            throw ((yr5) ((Object[]) k2)[2]).a();
        }
        throw ((yr5) ((Object[]) k)[2]).a();
    }

    @Override
    public final hs5 c() {
        boolean z = this.f;
        return new yd9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final hs5 d() {
        boolean z = this.f;
        return new zd9(this, new ae9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object l = be9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public vd9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public vd9(Object obj, Object[] objArr, int i, vd9 vd9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = vd9Var;
    }
}
