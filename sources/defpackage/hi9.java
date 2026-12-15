package defpackage;
public final class hi9 extends ou5 {
    public static final hi9 r = new hi9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient hi9 n;

    public hi9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = kv5.o(i);
        } else {
            i2 = 0;
        }
        Object h = ni9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = ni9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new hi9(h2, objArr, i, this);
                return;
            }
            throw ((bv5) ((Object[]) h2)[2]).a();
        }
        throw ((bv5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ki9 c() {
        boolean z = this.f;
        return new ki9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final li9 d() {
        boolean z = this.f;
        return new li9(this, new mi9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = ni9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public hi9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public hi9(Object obj, Object[] objArr, int i, hi9 hi9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = hi9Var;
    }
}
