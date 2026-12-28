package defpackage;
public final class nh9 extends uu5 {
    public static final nh9 r = new nh9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient nh9 n;

    public nh9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = pv5.o(i);
        } else {
            i2 = 0;
        }
        Object k = th9.k(objArr, i, i2, 0);
        if (!(k instanceof Object[])) {
            this.d = k;
            Object k2 = th9.k(objArr, i, i2, 1);
            if (!(k2 instanceof Object[])) {
                this.n = new nh9(k2, objArr, i, this);
                return;
            }
            throw ((gv5) ((Object[]) k2)[2]).a();
        }
        throw ((gv5) ((Object[]) k)[2]).a();
    }

    @Override
    public final pv5 c() {
        boolean z = this.f;
        return new qh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final pv5 d() {
        boolean z = this.f;
        return new rh9(this, new sh9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object l = th9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public nh9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public nh9(Object obj, Object[] objArr, int i, nh9 nh9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = nh9Var;
    }
}
