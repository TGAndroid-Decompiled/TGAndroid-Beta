package defpackage;
public final class eg5 implements mv3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final g3a a;
    public final i18 b;
    public final boolean[] c = new boolean[4];
    public final cg5 d;
    public final km7 e;
    public dg5 f;
    public long g;
    public String h;
    public v5c i;
    public boolean j;
    public long k;

    public eg5(g3a g3aVar) {
        this.a = g3aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new km7(178);
        this.b = new i18();
    }

    @Override
    public final void b(defpackage.i18 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg5.b(i18):void");
    }

    @Override
    public final void d() {
        hkd.a(this.c);
        cg5 cg5Var = this.d;
        cg5Var.c = false;
        cg5Var.a = 0;
        cg5Var.d = (byte) 0;
        dg5 dg5Var = this.f;
        if (dg5Var != null) {
            dg5Var.b = false;
            dg5Var.c = false;
            dg5Var.d = false;
            dg5Var.e = -1;
        }
        km7 km7Var = this.e;
        if (km7Var != null) {
            km7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        dg5 dg5Var = this.f;
        dg5Var.b = false;
        dg5Var.c = false;
        dg5Var.d = false;
        dg5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.h = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 2);
        this.i = e0;
        this.f = new dg5(e0);
        this.a.b(r84Var, iacVar);
    }

    @Override
    public final void e() {
    }
}
