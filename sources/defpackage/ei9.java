package defpackage;
public final class ei9 extends mu5 {
    public static final ei9 r = new ei9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ei9 n;

    public ei9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = iv5.o(i);
        } else {
            i2 = 0;
        }
        Object h = ki9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = ki9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new ei9(h2, objArr, i, this);
                return;
            }
            throw ((zu5) ((Object[]) h2)[2]).a();
        }
        throw ((zu5) ((Object[]) h)[2]).a();
    }

    @Override
    public final hi9 c() {
        boolean z = this.f;
        return new hi9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ii9 d() {
        boolean z = this.f;
        return new ii9(this, new ji9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = ki9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public ei9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ei9(Object obj, Object[] objArr, int i, ei9 ei9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ei9Var;
    }
}
