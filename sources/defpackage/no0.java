package defpackage;
public class no0 implements ao0 {
    public final h8c a;
    public mo0 b;
    public mo0 c;
    public mo0 d;
    public mo0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public no0(h8c h8cVar) {
        this.a = h8cVar;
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
    public int B1() {
        return a(this.b);
    }

    @Override
    public int F0() {
        return a(this.d);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    public final int a(mo0 mo0Var) {
        boolean z = false;
        if (mo0Var == null) {
            return 0;
        }
        h8c h8cVar = this.a;
        if ((h8cVar instanceof cb3) || (h8cVar == null ? l8c.I.o() : h8cVar.a())) {
            z = true;
        }
        return mo0Var.n(h8cVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new lo0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new lo0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new lo0(i2, i, (byte) 0);
    }

    @Override
    public final int i() {
        return a(this.e);
    }

    @Override
    public int k0() {
        return a(this.c);
    }

    @Override
    public float l1() {
        return 0.0f;
    }

    @Override
    public int m1() {
        return 0;
    }

    @Override
    public int y0() {
        return 0;
    }
}
