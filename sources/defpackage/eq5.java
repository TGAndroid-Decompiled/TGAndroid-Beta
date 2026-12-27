package defpackage;
public final class eq5 implements z14 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final rha a;
    public final te8 b;
    public final boolean[] c = new boolean[4];
    public final cq5 d;
    public final yx7 e;
    public dq5 f;
    public long g;
    public String h;
    public z5e i;
    public boolean j;
    public long k;

    public eq5(rha rhaVar) {
        this.a = rhaVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new yx7(178);
        this.b = new te8();
    }

    @Override
    public final void a(defpackage.te8 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq5.a(te8):void");
    }

    @Override
    public final void c() {
        rnf.a(this.c);
        cq5 cq5Var = this.d;
        cq5Var.c = false;
        cq5Var.a = 0;
        cq5Var.d = (byte) 0;
        dq5 dq5Var = this.f;
        if (dq5Var != null) {
            dq5Var.b = false;
            dq5Var.c = false;
            dq5Var.d = false;
            dq5Var.e = -1;
        }
        yx7 yx7Var = this.e;
        if (yx7Var != null) {
            yx7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        dq5 dq5Var = this.f;
        dq5Var.b = false;
        dq5Var.c = false;
        dq5Var.d = false;
        dq5Var.e = -1;
    }

    @Override
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.h = vaeVar.e;
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 2);
        this.i = E0;
        this.f = new dq5(E0);
        this.a.b(of4Var, vaeVar);
    }

    @Override
    public final void d() {
    }
}
