package defpackage;
public final class re9 extends yr5 {
    public static final re9 r = new re9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient re9 n;

    public re9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = us5.o(i);
        } else {
            i2 = 0;
        }
        Object h = xe9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = xe9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new re9(h2, objArr, i, this);
                return;
            }
            throw ((ls5) ((Object[]) h2)[2]).a();
        }
        throw ((ls5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ue9 c() {
        boolean z = this.f;
        return new ue9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ve9 d() {
        boolean z = this.f;
        return new ve9(this, new we9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = xe9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public re9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public re9(Object obj, Object[] objArr, int i, re9 re9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = re9Var;
    }
}
