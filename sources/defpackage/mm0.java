package defpackage;
public class mm0 implements zl0 {
    public final stb a;
    public lm0 b;
    public lm0 c;
    public lm0 d;
    public lm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public mm0(stb stbVar) {
        this.a = stbVar;
        float O = pl.O(1.0f);
        float O2 = pl.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = pl.O(1.0f);
        float O4 = pl.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final int Q1() {
        return a(this.e);
    }

    @Override
    public int V() {
        return a(this.c);
    }

    public final int a(lm0 lm0Var) {
        boolean z = false;
        if (lm0Var == null) {
            return 0;
        }
        stb stbVar = this.a;
        if ((stbVar instanceof x73) || (stbVar == null ? wtb.I.o() : stbVar.b())) {
            z = true;
        }
        return lm0Var.l(stbVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new km0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new km0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new km0(i2, i, (byte) 0);
    }

    @Override
    public int m0() {
        return 0;
    }

    @Override
    public float m1() {
        return 0.0f;
    }

    @Override
    public int p1() {
        return 0;
    }

    @Override
    public int v0() {
        return a(this.d);
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public int x1() {
        return a(this.b);
    }
}
