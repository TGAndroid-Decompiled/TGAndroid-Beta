package defpackage;
public final class vf5 implements fw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final h2a a;
    public final n08 b;
    public final boolean[] c = new boolean[4];
    public final tf5 d;
    public final dm7 e;
    public uf5 f;
    public long g;
    public String h;
    public y4c i;
    public boolean j;
    public long k;

    public vf5(h2a h2aVar) {
        this.a = h2aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new dm7(178);
        this.b = new n08();
    }

    @Override
    public final void b(defpackage.n08 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.b(n08):void");
    }

    @Override
    public final void d() {
        bjd.a(this.c);
        tf5 tf5Var = this.d;
        tf5Var.c = false;
        tf5Var.a = 0;
        tf5Var.d = (byte) 0;
        uf5 uf5Var = this.f;
        if (uf5Var != null) {
            uf5Var.b = false;
            uf5Var.c = false;
            uf5Var.d = false;
            uf5Var.e = -1;
        }
        dm7 dm7Var = this.e;
        if (dm7Var != null) {
            dm7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        uf5 uf5Var = this.f;
        uf5Var.b = false;
        uf5Var.c = false;
        uf5Var.d = false;
        uf5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.h = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 2);
        this.i = e0;
        this.f = new uf5(e0);
        this.a.b(j94Var, m9cVar);
    }

    @Override
    public final void e() {
    }
}
