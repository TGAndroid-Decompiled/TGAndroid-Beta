package defpackage;
public final class ac9 extends aq5 {
    public static final ac9 r = new ac9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ac9 n;

    public ac9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = wq5.o(i);
        } else {
            i2 = 0;
        }
        Object h = gc9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = gc9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new ac9(h2, objArr, i, this);
                return;
            }
            throw ((nq5) ((Object[]) h2)[2]).a();
        }
        throw ((nq5) ((Object[]) h)[2]).a();
    }

    @Override
    public final dc9 c() {
        boolean z = this.f;
        return new dc9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ec9 d() {
        boolean z = this.f;
        return new ec9(this, new fc9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = gc9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public ac9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ac9(Object obj, Object[] objArr, int i, ac9 ac9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ac9Var;
    }
}
