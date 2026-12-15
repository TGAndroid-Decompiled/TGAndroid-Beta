package defpackage;
public final class ok5 implements cy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final p8a a;
    public final v68 b;
    public final boolean[] c = new boolean[4];
    public final mk5 d;
    public final nq7 e;
    public nk5 f;
    public long g;
    public String h;
    public hcc i;
    public boolean j;
    public long k;

    public ok5(p8a p8aVar) {
        this.a = p8aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new nq7(178);
        this.b = new v68();
    }

    @Override
    public final void b(defpackage.v68 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok5.b(v68):void");
    }

    @Override
    public final void d() {
        xqd.a(this.c);
        mk5 mk5Var = this.d;
        mk5Var.c = false;
        mk5Var.a = 0;
        mk5Var.d = (byte) 0;
        nk5 nk5Var = this.f;
        if (nk5Var != null) {
            nk5Var.b = false;
            nk5Var.c = false;
            nk5Var.d = false;
            nk5Var.e = -1;
        }
        nq7 nq7Var = this.e;
        if (nq7Var != null) {
            nq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        nk5 nk5Var = this.f;
        nk5Var.b = false;
        nk5Var.c = false;
        nk5Var.d = false;
        nk5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.h = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 2);
        this.i = m0;
        this.f = new nk5(m0);
        this.a.b(eb4Var, xgcVar);
    }

    @Override
    public final void e() {
    }
}
