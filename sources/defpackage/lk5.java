package defpackage;
public final class lk5 implements by3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final m8a a;
    public final s68 b;
    public final boolean[] c = new boolean[4];
    public final jk5 d;
    public final kq7 e;
    public kk5 f;
    public long g;
    public String h;
    public dcc i;
    public boolean j;
    public long k;

    public lk5(m8a m8aVar) {
        this.a = m8aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new kq7(178);
        this.b = new s68();
    }

    @Override
    public final void b(defpackage.s68 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk5.b(s68):void");
    }

    @Override
    public final void d() {
        tqd.a(this.c);
        jk5 jk5Var = this.d;
        jk5Var.c = false;
        jk5Var.a = 0;
        jk5Var.d = (byte) 0;
        kk5 kk5Var = this.f;
        if (kk5Var != null) {
            kk5Var.b = false;
            kk5Var.c = false;
            kk5Var.d = false;
            kk5Var.e = -1;
        }
        kq7 kq7Var = this.e;
        if (kq7Var != null) {
            kq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        kk5 kk5Var = this.f;
        kk5Var.b = false;
        kk5Var.c = false;
        kk5Var.d = false;
        kk5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.h = tgcVar.e;
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 2);
        this.i = m0;
        this.f = new kk5(m0);
        this.a.b(db4Var, tgcVar);
    }

    @Override
    public final void e() {
    }
}
