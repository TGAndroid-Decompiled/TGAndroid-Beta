package defpackage;
public class jo0 implements wn0 {
    public final krd a;
    public io0 b;
    public io0 c;
    public io0 d;
    public io0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public jo0(krd krdVar) {
        this.a = krdVar;
        float O = an.O(1.0f);
        float O2 = an.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = an.O(1.0f);
        float O4 = an.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int E1() {
        return a(this.b);
    }

    @Override
    public int G0() {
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

    public final int a(io0 io0Var) {
        boolean z = false;
        if (io0Var == null) {
            return 0;
        }
        krd krdVar = this.a;
        if ((krdVar instanceof ua3) || (krdVar == null ? ord.I.o() : krdVar.a())) {
            z = true;
        }
        return io0Var.f(krdVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new ho0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new ho0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new ho0(i2, i, (byte) 0);
    }

    @Override
    public final int l() {
        return a(this.e);
    }

    @Override
    public int m0() {
        return a(this.c);
    }

    @Override
    public float o1() {
        return 0.0f;
    }

    @Override
    public int p1() {
        return 0;
    }

    @Override
    public int z0() {
        return 0;
    }
}
