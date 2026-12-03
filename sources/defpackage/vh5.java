package defpackage;
public final class vh5 implements dx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final y4a a;
    public final c38 b;
    public final boolean[] c = new boolean[4];
    public final th5 d;
    public final zn7 e;
    public uh5 f;
    public long g;
    public String h;
    public u7c i;
    public boolean j;
    public long k;

    public vh5(y4a y4aVar) {
        this.a = y4aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new zn7(178);
        this.b = new c38();
    }

    @Override
    public final void b(defpackage.c38 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh5.b(c38):void");
    }

    @Override
    public final void d() {
        kmd.a(this.c);
        th5 th5Var = this.d;
        th5Var.c = false;
        th5Var.a = 0;
        th5Var.d = (byte) 0;
        uh5 uh5Var = this.f;
        if (uh5Var != null) {
            uh5Var.b = false;
            uh5Var.c = false;
            uh5Var.d = false;
            uh5Var.e = -1;
        }
        zn7 zn7Var = this.e;
        if (zn7Var != null) {
            zn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        uh5 uh5Var = this.f;
        uh5Var.b = false;
        uh5Var.c = false;
        uh5Var.d = false;
        uh5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.h = iccVar.e;
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 2);
        this.i = e0;
        this.f = new uh5(e0);
        this.a.b(ga4Var, iccVar);
    }

    @Override
    public final void e() {
    }
}
