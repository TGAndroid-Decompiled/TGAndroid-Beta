package defpackage;
public final class pj5 implements nx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final l7a a;
    public final z58 b;
    public final boolean[] c = new boolean[4];
    public final nj5 d;
    public final yp7 e;
    public oj5 f;
    public long g;
    public String h;
    public jac i;
    public boolean j;
    public long k;

    public pj5(l7a l7aVar) {
        this.a = l7aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new yp7(178);
        this.b = new z58();
    }

    @Override
    public final void b(defpackage.z58 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.b(z58):void");
    }

    @Override
    public final void d() {
        yod.a(this.c);
        nj5 nj5Var = this.d;
        nj5Var.c = false;
        nj5Var.a = 0;
        nj5Var.d = (byte) 0;
        oj5 oj5Var = this.f;
        if (oj5Var != null) {
            oj5Var.b = false;
            oj5Var.c = false;
            oj5Var.d = false;
            oj5Var.e = -1;
        }
        yp7 yp7Var = this.e;
        if (yp7Var != null) {
            yp7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        oj5 oj5Var = this.f;
        oj5Var.b = false;
        oj5Var.c = false;
        oj5Var.d = false;
        oj5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.h = yecVar.e;
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 2);
        this.i = m0;
        this.f = new oj5(m0);
        this.a.b(oa4Var, yecVar);
    }

    @Override
    public final void e() {
    }
}
