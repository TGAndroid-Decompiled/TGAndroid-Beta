package defpackage;
public class om0 implements bm0 {
    public final wqb a;
    public nm0 b;
    public nm0 c;
    public nm0 d;
    public nm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public om0(wqb wqbVar) {
        this.a = wqbVar;
        float N = hm.N(1.0f);
        float N2 = hm.N(0.33333334f);
        this.n = N;
        this.r = N2;
        float N3 = hm.N(1.0f);
        float N4 = hm.N(0.6666667f);
        this.f = N3;
        this.h = N4;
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

    public final int a(nm0 nm0Var) {
        boolean z = false;
        if (nm0Var == null) {
            return 0;
        }
        wqb wqbVar = this.a;
        if ((wqbVar instanceof f73) || (wqbVar == null ? brb.I.o() : wqbVar.a())) {
            z = true;
        }
        return nm0Var.e(wqbVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new mm0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new mm0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new mm0(i2, i, (byte) 0);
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
