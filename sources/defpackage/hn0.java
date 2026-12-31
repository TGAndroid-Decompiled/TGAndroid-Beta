package defpackage;
public class hn0 implements um0 {
    public final wue a;
    public gn0 b;
    public gn0 c;
    public gn0 d;
    public gn0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public hn0(wue wueVar) {
        this.a = wueVar;
        float O = pm.O(1.0f);
        float O2 = pm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = pm.O(1.0f);
        float O4 = pm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override
    public int C0() {
        return a(this.d);
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    public final int a(gn0 gn0Var) {
        boolean z = false;
        if (gn0Var == null) {
            return 0;
        }
        wue wueVar = this.a;
        if ((wueVar instanceof j63) || (wueVar == null ? ave.I.o() : wueVar.a())) {
            z = true;
        }
        return gn0Var.e(wueVar, z);
    }

    @Override
    public int a0() {
        return a(this.c);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    @Override
    public float c1() {
        return 0.0f;
    }

    public final void d(int i, int i2) {
        this.b = new fn0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new fn0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new fn0(i2, i, (byte) 0);
    }

    @Override
    public int f1() {
        return 0;
    }

    @Override
    public final int j() {
        return a(this.e);
    }

    @Override
    public int o1() {
        return a(this.b);
    }

    @Override
    public int y0() {
        return 0;
    }
}
