package defpackage;
public final class jk5 implements zx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final j8a a;
    public final p68 b;
    public final boolean[] c = new boolean[4];
    public final hk5 d;
    public final hq7 e;
    public ik5 f;
    public long g;
    public String h;
    public wbc i;
    public boolean j;
    public long k;

    public jk5(j8a j8aVar) {
        this.a = j8aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new hq7(178);
        this.b = new p68();
    }

    @Override
    public final void b(defpackage.p68 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk5.b(p68):void");
    }

    @Override
    public final void d() {
        jqd.a(this.c);
        hk5 hk5Var = this.d;
        hk5Var.c = false;
        hk5Var.a = 0;
        hk5Var.d = (byte) 0;
        ik5 ik5Var = this.f;
        if (ik5Var != null) {
            ik5Var.b = false;
            ik5Var.c = false;
            ik5Var.d = false;
            ik5Var.e = -1;
        }
        hq7 hq7Var = this.e;
        if (hq7Var != null) {
            hq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        ik5 ik5Var = this.f;
        ik5Var.b = false;
        ik5Var.c = false;
        ik5Var.d = false;
        ik5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.h = mgcVar.e;
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 2);
        this.i = m0;
        this.f = new ik5(m0);
        this.a.b(bb4Var, mgcVar);
    }

    @Override
    public final void e() {
    }
}
