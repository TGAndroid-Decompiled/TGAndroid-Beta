package defpackage;
public class ol0 implements bl0 {
    public final trb a;
    public nl0 b;
    public nl0 c;
    public nl0 d;
    public nl0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public ol0(trb trbVar) {
        this.a = trbVar;
        float O = hl.O(1.0f);
        float O2 = hl.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = hl.O(1.0f);
        float O4 = hl.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final int Q1() {
        return a(this.e);
    }

    @Override
    public int X() {
        return a(this.c);
    }

    public final int a(nl0 nl0Var) {
        boolean z = false;
        if (nl0Var == null) {
            return 0;
        }
        trb trbVar = this.a;
        if ((trbVar instanceof j63) || (trbVar == null ? xrb.I.o() : trbVar.a())) {
            z = true;
        }
        return nl0Var.k(trbVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new ml0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new ml0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new ml0(i2, i, (byte) 0);
    }

    @Override
    public float m1() {
        return 0.0f;
    }

    @Override
    public int p0() {
        return 0;
    }

    @Override
    public int p1() {
        return 0;
    }

    @Override
    public int x0() {
        return a(this.d);
    }

    @Override
    public int x1() {
        return a(this.b);
    }
}
