package defpackage;
public final class gp5 implements x04 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final jga a;
    public final jd8 b;
    public final boolean[] c = new boolean[4];
    public final ep5 d;
    public final rw7 e;
    public fp5 f;
    public long g;
    public String h;
    public rkc i;
    public boolean j;
    public long k;

    public gp5(jga jgaVar) {
        this.a = jgaVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new rw7(178);
        this.b = new jd8();
    }

    @Override
    public final void b(defpackage.jd8 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp5.b(jd8):void");
    }

    @Override
    public final void d() {
        h1e.a(this.c);
        ep5 ep5Var = this.d;
        ep5Var.c = false;
        ep5Var.a = 0;
        ep5Var.d = (byte) 0;
        fp5 fp5Var = this.f;
        if (fp5Var != null) {
            fp5Var.b = false;
            fp5Var.c = false;
            fp5Var.d = false;
            fp5Var.e = -1;
        }
        rw7 rw7Var = this.e;
        if (rw7Var != null) {
            rw7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        fp5 fp5Var = this.f;
        fp5Var.b = false;
        fp5Var.c = false;
        fp5Var.d = false;
        fp5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.h = mpcVar.e;
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 2);
        this.i = I1;
        this.f = new fp5(I1);
        this.a.b(re4Var, mpcVar);
    }

    @Override
    public final void e() {
    }
}
