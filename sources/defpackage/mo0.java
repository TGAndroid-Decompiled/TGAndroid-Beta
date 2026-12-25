package defpackage;
public class mo0 implements zn0 {
    public final z6c a;
    public lo0 b;
    public lo0 c;
    public lo0 d;
    public lo0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public mo0(z6c z6cVar) {
        this.a = z6cVar;
        float O = cn.O(1.0f);
        float O2 = cn.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = cn.O(1.0f);
        float O4 = cn.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int A1() {
        return a(this.b);
    }

    @Override
    public int E0() {
        return a(this.d);
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    public final int a(lo0 lo0Var) {
        boolean z = false;
        if (lo0Var == null) {
            return 0;
        }
        z6c z6cVar = this.a;
        if ((z6cVar instanceof ab3) || (z6cVar == null ? d7c.I.o() : z6cVar.a())) {
            z = true;
        }
        return lo0Var.n(z6cVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new ko0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new ko0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new ko0(i2, i, (byte) 0);
    }

    @Override
    public final int i() {
        return a(this.e);
    }

    @Override
    public int j0() {
        return a(this.c);
    }

    @Override
    public float k1() {
        return 0.0f;
    }

    @Override
    public int l1() {
        return 0;
    }

    @Override
    public int x0() {
        return 0;
    }
}
