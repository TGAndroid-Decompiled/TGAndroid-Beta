package defpackage;
public class rm0 implements om0 {
    public final nvb a;
    public qm0 b;
    public qm0 c;
    public qm0 d;
    public qm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public rm0(nvb nvbVar) {
        this.a = nvbVar;
        float O = ul.O(1.0f);
        float O2 = ul.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = ul.O(1.0f);
        float O4 = ul.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int D0() {
        return a(this.d);
    }

    @Override
    public int D1() {
        return a(this.b);
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public int U() {
        return a(this.c);
    }

    @Override
    public final float W() {
        return this.h;
    }

    public final int a(qm0 qm0Var) {
        boolean z = false;
        if (qm0Var == null) {
            return 0;
        }
        nvb nvbVar = this.a;
        if ((nvbVar instanceof b83) || (nvbVar == null ? svb.I.o() : nvbVar.b())) {
            z = true;
        }
        return qm0Var.l(nvbVar, z);
    }

    @Override
    public final float a0() {
        return 0.0f;
    }

    @Override
    public final int a2() {
        return a(this.e);
    }

    public final void b(int i, int i2) {
        this.b = new pm0(i2, i, (byte) 0);
    }

    public final void c(int i, int i2) {
        this.d = new pm0(i2, i, (byte) 0);
    }

    public final void d(int i, int i2) {
        this.c = new pm0(i2, i, (byte) 0);
    }

    @Override
    public float h1() {
        return this.n;
    }

    @Override
    public final float l0() {
        return this.f;
    }

    @Override
    public float q1() {
        return 0.0f;
    }

    @Override
    public int r1() {
        return 0;
    }

    @Override
    public int s0() {
        return 0;
    }

    @Override
    public float u0() {
        return this.r;
    }
}
