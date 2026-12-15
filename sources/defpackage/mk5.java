package defpackage;
public final class mk5 implements cy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final n8a a;
    public final t68 b;
    public final boolean[] c = new boolean[4];
    public final kk5 d;
    public final lq7 e;
    public lk5 f;
    public long g;
    public String h;
    public fcc i;
    public boolean j;
    public long k;

    public mk5(n8a n8aVar) {
        this.a = n8aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new lq7(178);
        this.b = new t68();
    }

    @Override
    public final void b(defpackage.t68 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.b(t68):void");
    }

    @Override
    public final void d() {
        vqd.a(this.c);
        kk5 kk5Var = this.d;
        kk5Var.c = false;
        kk5Var.a = 0;
        kk5Var.d = (byte) 0;
        lk5 lk5Var = this.f;
        if (lk5Var != null) {
            lk5Var.b = false;
            lk5Var.c = false;
            lk5Var.d = false;
            lk5Var.e = -1;
        }
        lq7 lq7Var = this.e;
        if (lq7Var != null) {
            lq7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        lk5 lk5Var = this.f;
        lk5Var.b = false;
        lk5Var.c = false;
        lk5Var.d = false;
        lk5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.h = vgcVar.e;
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 2);
        this.i = m0;
        this.f = new lk5(m0);
        this.a.b(eb4Var, vgcVar);
    }

    @Override
    public final void e() {
    }
}
