package defpackage;
public class vm0 implements im0 {
    public final k0c a;
    public um0 b;
    public um0 c;
    public um0 d;
    public um0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public vm0(k0c k0cVar) {
        this.a = k0cVar;
        float O = bm.O(1.0f);
        float O2 = bm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int H0() {
        return 0;
    }

    @Override
    public int P0() {
        return a(this.d);
    }

    @Override
    public int P1() {
        return a(this.b);
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    public final int a(um0 um0Var) {
        boolean z = false;
        if (um0Var == null) {
            return 0;
        }
        k0c k0cVar = this.a;
        if ((k0cVar instanceof n83) || (k0cVar == null ? p0c.I.o() : k0cVar.a())) {
            z = true;
        }
        return um0Var.m(k0cVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new tm0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new tm0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new tm0(i2, i, (byte) 0);
    }

    @Override
    public final int j() {
        return a(this.e);
    }

    @Override
    public int r0() {
        return a(this.c);
    }

    @Override
    public float x1() {
        return 0.0f;
    }

    @Override
    public int y1() {
        return 0;
    }
}
