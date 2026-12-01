package defpackage;
public final class ch5 implements kw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final i4a a;
    public final m28 b;
    public final boolean[] c = new boolean[4];
    public final ah5 d;
    public final kn7 e;
    public bh5 f;
    public long g;
    public String h;
    public a7c i;
    public boolean j;
    public long k;

    public ch5(i4a i4aVar) {
        this.a = i4aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new kn7(178);
        this.b = new m28();
    }

    @Override
    public final void b(defpackage.m28 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch5.b(m28):void");
    }

    @Override
    public final void d() {
        kld.a(this.c);
        ah5 ah5Var = this.d;
        ah5Var.c = false;
        ah5Var.a = 0;
        ah5Var.d = (byte) 0;
        bh5 bh5Var = this.f;
        if (bh5Var != null) {
            bh5Var.b = false;
            bh5Var.c = false;
            bh5Var.d = false;
            bh5Var.e = -1;
        }
        kn7 kn7Var = this.e;
        if (kn7Var != null) {
            kn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        bh5 bh5Var = this.f;
        bh5Var.b = false;
        bh5Var.c = false;
        bh5Var.d = false;
        bh5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.h = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 2);
        this.i = c0;
        this.f = new bh5(c0);
        this.a.b(n94Var, nbcVar);
    }

    @Override
    public final void e() {
    }
}
